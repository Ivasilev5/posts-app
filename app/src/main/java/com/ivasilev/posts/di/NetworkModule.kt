package com.ivasilev.posts.di

import com.ivasilev.posts.BuildConfig
import com.ivasilev.posts.data.remote.PostApi
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import org.koin.dsl.module
import retrofit2.Retrofit
import retrofit2.converter.kotlinx.serialization.asConverterFactory
import retrofit2.create

val networkModule =
    module {
        single { Json { ignoreUnknownKeys = true } }
        single {
            OkHttpClient
                .Builder()
                .apply {
                    if (BuildConfig.DEBUG) {
                        addInterceptor(HttpLoggingInterceptor().setLevel(HttpLoggingInterceptor.Level.BASIC))
                    }
                }.build()
        }
        single {
            Retrofit
                .Builder()
                .baseUrl(BuildConfig.BASE_URL)
                .client(get())
                .addConverterFactory(get<Json>().asConverterFactory("application/json; charset=utf-8".toMediaType()))
                .build()
        }
        single { get<Retrofit>().create<PostApi>() }
    }
