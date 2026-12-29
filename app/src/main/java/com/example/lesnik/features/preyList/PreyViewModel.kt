package com.example.lesnik.features.preyList

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.lesnik.data.DataRepository
import com.example.lesnik.data.UiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class PreyViewModel(
    private val repository: DataRepository = DataRepository()
) : ViewModel() {

    private val _uiState = MutableStateFlow<UiState<List<PreyItem>>>(UiState.Loading)
    val uiState: StateFlow<UiState<List<PreyItem>>> = _uiState.asStateFlow()

    init {
        loadPreyList()
    }

    fun loadPreyList() {
        viewModelScope.launch {
            repository.getPreyList().collect { state ->
                _uiState.value = state
            }
        }
    }
}
