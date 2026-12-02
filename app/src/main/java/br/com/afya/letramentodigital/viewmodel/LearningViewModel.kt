package br.com.afya.letramentodigital.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import br.com.afya.letramentodigital.data.local.LessonRecord
import br.com.afya.letramentodigital.data.remote.RemotePost
import br.com.afya.letramentodigital.data.repository.LearningRepository
import br.com.afya.letramentodigital.datastore.UserPreferences
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

sealed interface RemoteUiState {
    data object Loading : RemoteUiState
    data class Success(val items: List<RemotePost>) : RemoteUiState
    data class Error(val message: String) : RemoteUiState
}

class LearningViewModel(
    private val repository: LearningRepository,
    private val preferences: UserPreferences
) : ViewModel() {
    val completedLessons: StateFlow<List<LessonRecord>> = repository.completedLessons
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList())
    val darkMode: StateFlow<Boolean> = preferences.darkMode
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), false)

    private val _remoteState = MutableStateFlow<RemoteUiState>(RemoteUiState.Loading)
    val remoteState: StateFlow<RemoteUiState> = _remoteState.asStateFlow()

    init { refreshCommunityContent() }

    fun completeLesson(id: Int, title: String) = viewModelScope.launch {
        repository.completeLesson(id, title)
    }

    fun deleteRecord(id: Int) = viewModelScope.launch { repository.removeRecord(id) }
    fun clearHistory() = viewModelScope.launch { repository.clearHistory() }
    fun updateRecordTitle(id: Int, title: String) = viewModelScope.launch {
        repository.renameRecord(id, title)
    }
    fun setDarkMode(enabled: Boolean) = viewModelScope.launch {
        preferences.setDarkMode(enabled)
    }

    fun refreshCommunityContent() = viewModelScope.launch {
        _remoteState.value = RemoteUiState.Loading
        _remoteState.value = try {
            RemoteUiState.Success(repository.loadCommunityContent())
        } catch (exception: Exception) {
            RemoteUiState.Error(exception.localizedMessage ?: "Não foi possível carregar o conteúdo. Verifique sua conexão.")
        }
    }
}
