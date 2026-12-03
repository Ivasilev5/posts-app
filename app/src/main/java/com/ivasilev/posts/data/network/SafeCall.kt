package com.ivasilev.posts.data.network

import com.ivasilev.posts.domain.util.DataError
import com.ivasilev.posts.domain.util.Result
import kotlinx.serialization.SerializationException
import retrofit2.HttpException
import java.io.IOException
import java.net.SocketTimeoutException
import kotlin.coroutines.cancellation.CancellationException

suspend inline fun <T> safeCall(execute: suspend () -> T): Result<T, DataError.Network> =
    try {
        Result.Success(execute())
    } catch (e: CancellationException) {
        throw e
    } catch (e: SocketTimeoutException) {
        Result.Error(DataError.Network.REQUEST_TIMEOUT)
    } catch (e: IOException) {
        Result.Error(DataError.Network.NO_INTERNET)
    } catch (e: SerializationException) {
        Result.Error(DataError.Network.SERIALIZATION)
    } catch (e: HttpException) {
        Result.Error(e.code().toNetworkError())
    } catch (e: Exception) {
        Result.Error(DataError.Network.UNKNOWN)
    }

fun Int.toNetworkError(): DataError.Network =
    when (this) {
        404 -> DataError.Network.NOT_FOUND
        408 -> DataError.Network.REQUEST_TIMEOUT
        in 500..599 -> DataError.Network.SERVER_ERROR
        else -> DataError.Network.UNKNOWN
    }
