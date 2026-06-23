package com.example.feature.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import org.koin.compose.koinInject
import org.koin.compose.viewmodel.koinViewModel

@Composable
internal fun HomeScreen(
    modifier: Modifier = Modifier,
    state: HomeScreenState,
    toDetail: () -> Unit
) {
    Column(modifier = modifier) {
        Text(
            text = state.text,
        )
        Button(
            onClick = toDetail,
        ){
            Text("Go to detail")
        }
    }
}

@Composable
internal fun HomeScreen(
    modifier: Modifier,
    viewModel: HomeScreenViewModel = koinViewModel(),
    toDetail: () -> Unit,
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    HomeScreen(
        modifier = modifier,
        state = state,
        toDetail = toDetail
    )
}


@Preview
@Composable
fun HomeScreenPreview() {
    MaterialTheme() {
        HomeScreen(
            modifier = Modifier.fillMaxWidth(),
            state = HomeScreenState(
                text = "Preview"
            ),
            toDetail = {}
        )
    }
}