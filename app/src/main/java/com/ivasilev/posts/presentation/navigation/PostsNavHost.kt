package com.ivasilev.posts.presentation.navigation

import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.runtime.Composable
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.compose.dropUnlessResumed
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.ivasilev.posts.presentation.details.PostDetailsRoot
import com.ivasilev.posts.presentation.list.PostListRoot

private const val TRANSITION_MILLIS = 300

@Composable
fun PostsNavHost(navController: NavHostController = rememberNavController()) {
    NavHost(
        navController = navController,
        startDestination = PostListRoute,
        enterTransition = {
            slideInHorizontally(tween(TRANSITION_MILLIS)) { it } + fadeIn(tween(TRANSITION_MILLIS))
        },
        exitTransition = { fadeOut(tween(TRANSITION_MILLIS)) },
        popEnterTransition = { fadeIn(tween(TRANSITION_MILLIS)) },
        popExitTransition = {
            slideOutHorizontally(tween(TRANSITION_MILLIS)) { it } + fadeOut(tween(TRANSITION_MILLIS))
        },
    ) {
        composable<PostListRoute> { entry ->
            PostListRoot(
                onPostClick = { postId ->
                    if (entry.lifecycle.currentState == Lifecycle.State.RESUMED) {
                        navController.navigate(PostDetailsRoute(postId))
                    }
                },
            )
        }
        composable<PostDetailsRoute> {
            PostDetailsRoot(onBack = dropUnlessResumed { navController.navigateUp() })
        }
    }
}
