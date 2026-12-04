package com.ivasilev.posts

import android.app.Application
import com.ivasilev.posts.di.dataModule
import com.ivasilev.posts.di.networkModule
import com.ivasilev.posts.di.presentationModule
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger
import org.koin.core.context.startKoin

class PostsApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        startKoin {
            if (BuildConfig.DEBUG) androidLogger()
            androidContext(this@PostsApplication)
            modules(networkModule, dataModule, presentationModule)
        }
    }
}
