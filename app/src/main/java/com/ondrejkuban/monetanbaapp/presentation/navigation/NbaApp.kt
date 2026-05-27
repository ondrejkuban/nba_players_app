package com.ondrejkuban.monetanbaapp.presentation.navigation

import androidx.compose.runtime.Composable
import com.ondrejkuban.monetanbaapp.data.remote.RetrofitInstance
import com.ondrejkuban.monetanbaapp.data.repository.RemotePlayersRepository
import com.ondrejkuban.monetanbaapp.presentation.players.PlayersScreen
import com.ondrejkuban.monetanbaapp.presentation.players.PlayersViewModelFactory
import androidx.lifecycle.viewmodel.compose.viewModel
import com.ondrejkuban.monetanbaapp.presentation.players.PlayersViewModel


@Composable
fun NbaApp() {
    val repository = RemotePlayersRepository(RetrofitInstance.api)

    val playersViewModel = viewModel<PlayersViewModel>(
        factory = PlayersViewModelFactory(repository)
    )

    PlayersScreen(viewModel = playersViewModel)
}