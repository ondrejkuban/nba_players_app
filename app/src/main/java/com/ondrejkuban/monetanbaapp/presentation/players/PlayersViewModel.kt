package com.ondrejkuban.monetanbaapp.presentation.players

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ondrejkuban.monetanbaapp.domain.model.Player
import com.ondrejkuban.monetanbaapp.domain.model.Team
import com.ondrejkuban.monetanbaapp.data.repository.PlayersRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class PlayersUiState(
    val players: List<Player> = emptyList(),
    val selectedPlayer: Player? = null,
    val selectedTeam: Team? = null,
    val isLoading: Boolean = false,
    val isLoadingMore: Boolean = false,
    val errorMessage: String? = null,
    val nextCursor: Int? = null
)

class PlayersViewModel(
    private val repository: PlayersRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(PlayersUiState())
    val uiState: StateFlow<PlayersUiState> = _uiState.asStateFlow()

    fun loadPlayers() {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(
                isLoading = true,
                errorMessage = null
            )

            try {
                val page = repository.getPlayers()

                _uiState.value = _uiState.value.copy(
                    players = page.players,
                    nextCursor = page.nextCursor,
                    isLoading = false
                )
            } catch (exception: Exception) {
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    errorMessage = exception.message
                )
            }
        }
    }

    fun loadNextPlayers() {
        val currentState = _uiState.value
        val cursor = currentState.nextCursor ?: return

        if (currentState.isLoadingMore) return

        viewModelScope.launch {
            _uiState.value = currentState.copy(
                isLoadingMore = true,
                errorMessage = null
            )

            try {
                val page = repository.getPlayers(cursor = cursor)

                _uiState.value = _uiState.value.copy(
                    players = _uiState.value.players + page.players,
                    nextCursor = page.nextCursor,
                    isLoadingMore = false
                )
            } catch (exception: Exception) {
                _uiState.value = _uiState.value.copy(
                    isLoadingMore = false,
                    errorMessage = exception.message
                )
            }
        }
    }

    fun selectPlayer(player: Player) {
        _uiState.value = _uiState.value.copy(selectedPlayer = player)
    }

    fun selectTeam(team: Team) {
        _uiState.value = _uiState.value.copy(selectedTeam = team)
    }

    fun clearPlayer(){
        _uiState.value = _uiState.value.copy(selectedPlayer = null)
    }

    fun clearTeam() {
        _uiState.value = _uiState.value.copy(selectedTeam = null)
    }
}
