package com.ivasilev.posts.presentation.list

import android.content.res.Configuration.UI_MODE_NIGHT_YES
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.calculateEndPadding
import androidx.compose.foundation.layout.calculateStartPadding
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clipToBounds
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.res.pluralStringResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.ivasilev.posts.R
import com.ivasilev.posts.domain.util.DataError
import com.ivasilev.posts.presentation.designsystem.components.ErrorState
import com.ivasilev.posts.presentation.designsystem.components.LoadingIndicator
import com.ivasilev.posts.presentation.designsystem.theme.PostsTheme
import com.ivasilev.posts.presentation.util.toErrorUi
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun PostListRoot(
    onPostClick: (Int) -> Unit,
    viewModel: PostListViewModel = koinViewModel(),
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    PostListScreen(
        state = state,
        onPostClick = onPostClick,
        onRetry = viewModel::onRetry,
    )
}

@Composable
fun PostListScreen(
    state: PostListUiState,
    onPostClick: (Int) -> Unit,
    onRetry: () -> Unit,
) {
    Scaffold(containerColor = MaterialTheme.colorScheme.background) { innerPadding ->
        val error = state.error
        when {
            state.isLoading ->
                CenteredState(innerPadding) { LoadingIndicator() }
            error != null ->
                CenteredState(innerPadding) { ErrorState(error = error, onRetry = onRetry) }
            else -> PostList(posts = state.posts, onPostClick = onPostClick, innerPadding = innerPadding)
        }
    }
}

@Composable
private fun PostList(
    posts: List<PostUi>,
    onPostClick: (Int) -> Unit,
    innerPadding: PaddingValues,
) {
    val layoutDirection = LocalLayoutDirection.current
    LazyColumn(
        modifier =
            Modifier
                .fillMaxSize()
                .padding(
                    start = innerPadding.calculateStartPadding(layoutDirection),
                    top = innerPadding.calculateTopPadding(),
                    end = innerPadding.calculateEndPadding(layoutDirection),
                ).clipToBounds(),
        state = rememberLazyListState(),
        contentPadding =
            PaddingValues(
                start = 16.dp,
                end = 16.dp,
                bottom = 16.dp + innerPadding.calculateBottomPadding(),
            ),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        item(key = "header") {
            PostListHeader(
                count = posts.size.takeIf { it > 0 },
                modifier = Modifier.padding(bottom = 12.dp),
            )
        }
        if (posts.isEmpty()) {
            item(key = "empty") {
                Text(
                    text = stringResource(R.string.posts_empty),
                    modifier =
                        Modifier
                            .fillParentMaxWidth()
                            .padding(top = 120.dp),
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    textAlign = TextAlign.Center,
                )
            }
        }
        items(items = posts, key = { it.id }) { post ->
            PostCard(post = post, onClick = { onPostClick(post.id) })
        }
    }
}

@Composable
private fun CenteredState(
    innerPadding: PaddingValues,
    content: @Composable () -> Unit,
) {
    Column(
        modifier =
            Modifier
                .fillMaxSize()
                .padding(innerPadding),
    ) {
        PostListHeader(count = null, modifier = Modifier.padding(horizontal = 16.dp))
        Box(
            modifier =
                Modifier
                    .fillMaxWidth()
                    .weight(1f)
                    .padding(horizontal = 16.dp),
            contentAlignment = Alignment.Center,
        ) {
            content()
        }
    }
}

@Composable
private fun PostListHeader(
    count: Int?,
    modifier: Modifier = Modifier,
) {
    Column(modifier = modifier.padding(top = 16.dp)) {
        Text(
            text = stringResource(R.string.posts_title),
            style = MaterialTheme.typography.headlineMedium,
            color = MaterialTheme.colorScheme.onBackground,
        )
        if (count != null) {
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = pluralStringResource(R.plurals.posts_count, count, count),
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
    }
}

private val previewPosts =
    listOf(
        PostUi(
            id = 1,
            title = "sunt aut facere repellat provident occaecati excepturi optio reprehenderit",
            preview =
                "quia et suscipit suscipit recusandae consequuntur expedita et cum reprehenderit " +
                    "molestiae ut ut quas totam nostrum rerum est autem sunt rem eveniet architecto",
        ),
        PostUi(
            id = 2,
            title = "qui est esse",
            preview = "est rerum tempore vitae sequi sint nihil reprehenderit dolor beatae ea dolores neque",
        ),
        PostUi(
            id = 3,
            title = "ea molestias quasi exercitationem repellat qui ipsa sit aut",
            preview =
                "et iusto sed quo iure voluptatem occaecati omnis eligendi aut ad voluptatem " +
                    "doloribus vel accusantium quis pariatur",
        ),
    )

@Composable
private fun PostListPreview(state: PostListUiState) {
    PostsTheme {
        PostListScreen(
            state = state,
            onPostClick = {},
            onRetry = {},
        )
    }
}

@Preview(name = "Content")
@Preview(name = "Content · Dark", uiMode = UI_MODE_NIGHT_YES)
@Composable
private fun PostListContentPreview() {
    PostListPreview(PostListUiState(posts = previewPosts, isLoading = false))
}

@Preview(name = "Loading")
@Preview(name = "Loading · Dark", uiMode = UI_MODE_NIGHT_YES)
@Composable
private fun PostListLoadingPreview() {
    PostListPreview(PostListUiState())
}

@Preview(name = "Empty")
@Preview(name = "Empty · Dark", uiMode = UI_MODE_NIGHT_YES)
@Composable
private fun PostListEmptyPreview() {
    PostListPreview(PostListUiState(isLoading = false))
}

@Preview(name = "Error")
@Preview(name = "Error · Dark", uiMode = UI_MODE_NIGHT_YES)
@Composable
private fun PostListErrorPreview() {
    PostListPreview(
        PostListUiState(isLoading = false, error = DataError.Network.NO_INTERNET.toErrorUi()),
    )
}
