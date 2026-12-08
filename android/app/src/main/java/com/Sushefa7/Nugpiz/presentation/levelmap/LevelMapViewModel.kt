package com.Sushefa7.Nugpiz.presentation.levelmap

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.Sushefa7.Nugpiz.domain.repository.CatalogRepository
import com.Sushefa7.Nugpiz.domain.repository.ProgressRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class StageNode(
    val index: Int,
    val zones: Int,
    val quota: Int,
    val stars: Int,
    val unlocked: Boolean,
    val current: Boolean
)

data class LevelMapUiState(
    val nodes: List<StageNode> = emptyList()
)

class LevelMapViewModel(
    private val progress: ProgressRepository,
    private val catalog: CatalogRepository
) : ViewModel() {

    private val _state = MutableStateFlow(LevelMapUiState())
    val state: StateFlow<LevelMapUiState> = _state.asStateFlow()

    init {
        viewModelScope.launch {
            progress.profile.collect { profile ->
                _state.value = LevelMapUiState(
                    nodes = catalog.stages.map { stage ->
                        StageNode(
                            index = stage.index,
                            zones = stage.zones.size,
                            quota = stage.quota,
                            stars = profile.starsOf(stage.index),
                            unlocked = stage.index <= profile.highestStage,
                            current = stage.index == profile.highestStage
                        )
                    }
                )
            }
        }
    }
}
