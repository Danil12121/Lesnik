package com.example.lesnik.data

import com.example.lesnik.R
import com.example.lesnik.features.MockData
import com.example.lesnik.features.preyList.PreyItem
import com.example.lesnik.features.regionsList.RegionItem
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlin.time.Duration.Companion.milliseconds

object DataConfig {
    var dataFetchDelayMs: Long = 2000L

    var simulateError: Boolean = false

    var simulateEmpty: Boolean = false
}

class DataRepository {
    fun getRegions(): Flow<UiState<List<RegionItem>>> = flow {
        emit(UiState.Loading)
        delay(DataConfig.dataFetchDelayMs.milliseconds)

        if (DataConfig.simulateError) {
            emit(UiState.Error((R.string.error_loading_regions)))
            return@flow
        }

        val list = if (DataConfig.simulateEmpty) emptyList() else MockData.regions
        if (list.isEmpty()) {
            emit(UiState.Empty)
        } else {
            emit(UiState.Success(list))
        }
    }

    fun getPreyList(): Flow<UiState<List<PreyItem>>> = flow {
        emit(UiState.Loading)
        delay(DataConfig.dataFetchDelayMs.milliseconds)

        if (DataConfig.simulateError) {
            emit(UiState.Error((R.string.error_loading_prey)))
            return@flow
        }

        val list = if (DataConfig.simulateEmpty) emptyList() else MockData.preyList
        if (list.isEmpty()) {
            emit(UiState.Empty)
        } else {
            emit(UiState.Success(list))
        }
    }
}
