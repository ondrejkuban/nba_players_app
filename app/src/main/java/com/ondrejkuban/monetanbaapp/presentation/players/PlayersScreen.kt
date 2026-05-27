package com.ondrejkuban.monetanbaapp.presentation.players

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.ondrejkuban.monetanbaapp.R

@Composable
fun PlayersScreen(
    viewModel: PlayersViewModel
) {
    val uiState by viewModel.uiState.collectAsState()
    val listState = rememberLazyListState()

    uiState.selectedPlayer?.let { player ->
        PlayerDetailDialog(
            player = player,
            onTeamClick = viewModel::selectTeam,
            onDismiss = viewModel::clearPlayer
        )
    }

    uiState.selectedTeam?.let { team ->
        TeamDetailDialog(
            team = team,
            onDismiss = viewModel::clearTeam
        )
    }

    LaunchedEffect(Unit) {
        viewModel.loadPlayers()
    }

    val shouldLoadMore by remember {
        derivedStateOf {
            val lastVisibleItem = listState.layoutInfo.visibleItemsInfo.lastOrNull()?.index
            val totalItems = listState.layoutInfo.totalItemsCount

            lastVisibleItem != null && totalItems > 0 && lastVisibleItem >= totalItems - 5
        }
    }

    LaunchedEffect(shouldLoadMore) {
        if (shouldLoadMore) {
            viewModel.loadNextPlayers()
        }
    }

    when {
        uiState.isLoading -> {
            CircularProgressIndicator(
                modifier = Modifier.padding(24.dp)
            )
        }

        uiState.errorMessage != null -> {
            Text(
                text = uiState.errorMessage ?: stringResource(R.string.error_unknown),
                modifier = Modifier.padding(24.dp),
                color = MaterialTheme.colorScheme.error
            )
        }
        else -> {
            LazyColumn(
                state = listState,
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(16.dp)
            ){
                items(
                    items = uiState.players,
                    key = { player -> player.id}
                ){ player ->
                    PlayerListItem(player = player) {
                        viewModel.selectPlayer(player)
                    }
                    HorizontalDivider()
                }
            }
            if (uiState.isLoadingMore){
                CircularProgressIndicator(
                    modifier = Modifier.padding(24.dp)
                )
            }
        }
    }
}
