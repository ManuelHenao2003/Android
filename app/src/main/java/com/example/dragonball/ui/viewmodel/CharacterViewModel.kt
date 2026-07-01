package com.example.dragonball.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.dragonball.domain.model.Character
import com.example.dragonball.domain.usecase.GetCharactersUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class CharacterViewModel @Inject constructor(
    private val getCharactersUseCase: GetCharactersUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(CharacterUiState())
    val uiState: StateFlow<CharacterUiState> = _uiState.asStateFlow()

    private var allCharacters: List<Character> = emptyList()

    fun loadAllCharacters() {
        viewModelScope.launch {
            try {
                _uiState.value = CharacterUiState(isLoading = true)
                allCharacters =   getCharactersUseCase()
                _uiState.value = CharacterUiState(characters = allCharacters)
            } catch (e: Exception) {
                _uiState.value = CharacterUiState(
                    errorMessage = e.message ?: "Error desconocido"
                )
            }
        }
    }

    fun searchCharacters(query: String) {
        if (query.isBlank()) {
            _uiState.value = CharacterUiState(characters = allCharacters)
            return
        }
        val filtered = allCharacters.filter {
            it.name.contains(query, ignoreCase = true)
        }
        _uiState.value = CharacterUiState(characters = filtered)
    }
}
