package com.example.lesnik.features.regionsList

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.lesnik.data.DataRepository
import com.example.lesnik.data.UiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class RegionsViewModel(
    private val repository: DataRepository = DataRepository()
) : ViewModel() {

    private val _uiState = MutableStateFlow<UiState<List<RegionItem>>>(UiState.Loading)
    val uiState: StateFlow<UiState<List<RegionItem>>> = _uiState.asStateFlow()

    init {
        loadRegions()
    }

    fun loadRegions() {
        viewModelScope.launch {
            repository.getRegions().collect { state ->
                _uiState.value = state
            }
        }
    }
}
