package com.ivasilev.posts.data.network

import assertk.assertThat
import assertk.assertions.isEqualTo
import assertk.assertions.isInstanceOf
import assertk.assertions.isNotNull
import com.ivasilev.posts.domain.util.DataError
import com.ivasilev.posts.domain.util.Result
import kotlinx.coroutines.test.runTest
import kotlinx.serialization.SerializationException
import okhttp3.ResponseBody.Companion.toResponseBody
import org.junit.jupiter.api.Test
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.Arguments
import org.junit.jupiter.params.provider.MethodSource
import retrofit2.HttpException
import retrofit2.Response
import java.net.ConnectException
import java.net.SocketTimeoutException
import java.net.UnknownHostException
import java.util.stream.Stream
import kotlin.coroutines.cancellation.CancellationException

class SafeCallTest {
    @Test
    fun `returns success when call completes`() =
        runTest {
            assertThat(safeCall { 42 }).isEqualTo(Result.Success(42))
        }

    @ParameterizedTest
    @MethodSource("exceptions")
    fun `maps exception to network error`(
        exception: Exception,
        expected: DataError.Network,
    ) = runTest {
        assertThat(safeCall<Int> { throw exception }).isEqualTo(Result.Error(expected))
    }

    @Test
    fun `rethrows cancellation`() =
        runTest {
            val result = runCatching { safeCall<Int> { throw CancellationException("cancelled") } }

            assertThat(result.exceptionOrNull()).isNotNull().isInstanceOf<CancellationException>()
        }

    companion object {
        @JvmStatic
        fun exceptions(): Stream<Arguments> =
            Stream.of(
                Arguments.of(UnknownHostException(), DataError.Network.NO_INTERNET),
                Arguments.of(ConnectException(), DataError.Network.NO_INTERNET),
                Arguments.of(SocketTimeoutException(), DataError.Network.REQUEST_TIMEOUT),
                Arguments.of(SerializationException(), DataError.Network.SERIALIZATION),
                Arguments.of(httpException(404), DataError.Network.NOT_FOUND),
                Arguments.of(httpException(503), DataError.Network.SERVER_ERROR),
                Arguments.of(httpException(400), DataError.Network.UNKNOWN),
                Arguments.of(IllegalStateException(), DataError.Network.UNKNOWN),
            )

        private fun httpException(code: Int) = HttpException(Response.error<Any>(code, "".toResponseBody()))
    }
}
