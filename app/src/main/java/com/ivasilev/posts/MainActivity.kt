package com.ivasilev.posts

import android.content.Context
import android.content.res.Configuration
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.ivasilev.posts.presentation.designsystem.theme.PostsTheme
import com.ivasilev.posts.presentation.list.PostListRoot
import java.util.Locale

class MainActivity : ComponentActivity() {
    override fun attachBaseContext(newBase: Context) {
        val configuration =
            Configuration(newBase.resources.configuration).apply {
                setLocale(Locale.forLanguageTag("ru"))
            }
        super.attachBaseContext(newBase.createConfigurationContext(configuration))
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PostsTheme {
                PostListRoot(onPostClick = {})
            }
        }
    }
}
