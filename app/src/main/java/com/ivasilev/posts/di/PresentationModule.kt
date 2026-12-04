package com.ivasilev.posts.di

import com.ivasilev.posts.presentation.details.PostDetailsViewModel
import com.ivasilev.posts.presentation.list.PostListViewModel
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val presentationModule =
    module {
        viewModelOf(::PostListViewModel)
        viewModelOf(::PostDetailsViewModel)
    }
