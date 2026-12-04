package com.ivasilev.posts.presentation.details

import android.content.res.Configuration.UI_MODE_NIGHT_YES
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.WindowInsetsSides
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.only
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.ivasilev.posts.R
import com.ivasilev.posts.domain.model.Post
import com.ivasilev.posts.domain.util.DataError
import com.ivasilev.posts.presentation.designsystem.components.BackButton
import com.ivasilev.posts.presentation.designsystem.components.ErrorState
import com.ivasilev.posts.presentation.designsystem.components.IdChip
import com.ivasilev.posts.presentation.designsystem.components.LoadingIndicator
import com.ivasilev.posts.presentation.designsystem.theme.PostsTheme
import com.ivasilev.posts.presentation.util.toErrorUi
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun PostDetailsRoot(
    onBack: () -> Unit,
    viewModel: PostDetailsViewModel = koinViewModel(),
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    PostDetailsScreen(
        state = state,
        onBack = onBack,
        onRetry = viewModel::onRetry,
    )
}

@Composable
fun PostDetailsScreen(
    state: PostDetailsUiState,
    onBack: () -> Unit,
    onRetry: () -> Unit,
) {
    Scaffold(
        containerColor = MaterialTheme.colorScheme.background,
        topBar = { PostDetailsTopBar(onBack = onBack) },
    ) { innerPadding ->
        val modifier =
            Modifier
                .fillMaxSize()
                .padding(innerPadding)
        val error = state.error
        val post = state.post
        when {
            state.isLoading ->
                Box(modifier = modifier, contentAlignment = Alignment.Center) {
                    LoadingIndicator()
                }
            error != null ->
                Box(modifier = modifier.padding(horizontal = 16.dp), contentAlignment = Alignment.Center) {
                    ErrorState(error = error, onRetry = onRetry)
                }
            post != null -> PostDetailsContent(post = post, modifier = modifier)
        }
    }
}

@Composable
private fun PostDetailsTopBar(onBack: () -> Unit) {
    Row(
        modifier =
            Modifier
                .fillMaxWidth()
                .windowInsetsPadding(
                    WindowInsets.safeDrawing.only(WindowInsetsSides.Top + WindowInsetsSides.Horizontal),
                ).height(56.dp)
                .padding(horizontal = 8.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        BackButton(onClick = onBack)
        Spacer(modifier = Modifier.width(8.dp))
        Text(
            text = stringResource(R.string.post_details_title),
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.onBackground,
        )
    }
}

@Composable
private fun PostDetailsContent(
    post: Post,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier =
            modifier
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        IdChip(id = post.id)
        Text(
            text = post.title,
            style = MaterialTheme.typography.headlineMedium,
            color = MaterialTheme.colorScheme.onBackground,
        )
        Surface(
            modifier = Modifier.fillMaxWidth(),
            shape = MaterialTheme.shapes.large,
            color = MaterialTheme.colorScheme.surface,
        ) {
            Text(
                text = post.body,
                modifier = Modifier.padding(20.dp),
                style = MaterialTheme.typography.bodyLarge,
            )
        }
    }
}

private val previewPost =
    Post(
        id = 1,
        title = "sunt aut facere repellat provident occaecati excepturi optio reprehenderit",
        body =
            "quia et suscipit\nsuscipit recusandae consequuntur expedita et cum\n" +
                "reprehenderit molestiae ut ut quas totam\nnostrum rerum est autem sunt rem eveniet architecto",
    )

@Composable
private fun PostDetailsPreview(state: PostDetailsUiState) {
    PostsTheme {
        PostDetailsScreen(state = state, onBack = {}, onRetry = {})
    }
}

@Preview(name = "Content")
@Preview(name = "Content · Dark", uiMode = UI_MODE_NIGHT_YES)
@Composable
private fun PostDetailsContentPreview() {
    PostDetailsPreview(PostDetailsUiState(post = previewPost, isLoading = false))
}

@Preview(name = "Loading")
@Preview(name = "Loading · Dark", uiMode = UI_MODE_NIGHT_YES)
@Composable
private fun PostDetailsLoadingPreview() {
    PostDetailsPreview(PostDetailsUiState())
}

@Preview(name = "Error")
@Preview(name = "Error · Dark", uiMode = UI_MODE_NIGHT_YES)
@Composable
private fun PostDetailsErrorPreview() {
    PostDetailsPreview(
        PostDetailsUiState(isLoading = false, error = DataError.Network.NOT_FOUND.toErrorUi()),
    )
}
