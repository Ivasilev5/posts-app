package com.ivasilev.posts.di

import com.ivasilev.posts.data.repository.PostRepositoryImpl
import com.ivasilev.posts.domain.repository.PostRepository
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.bind
import org.koin.dsl.module

val dataModule =
    module {
        singleOf(::PostRepositoryImpl) bind PostRepository::class
    }
