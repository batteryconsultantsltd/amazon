package com.Sushefa7.Nugpiz.presentation.collection

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.Sushefa7.Nugpiz.domain.model.ParcelKind
import com.Sushefa7.Nugpiz.domain.model.StickerId
import com.Sushefa7.Nugpiz.domain.repository.CatalogRepository
import com.Sushefa7.Nugpiz.domain.repository.ProgressRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class StickerSlot(
    val id: StickerId,
    val kind: ParcelKind,
    val unlocked: Boolean
)

data class CollectionUiState(
    val slots: List<StickerSlot> = emptyList(),
    val owned: Int = 0,
    val total: Int = 0
)

class CollectionViewModel(
    private val progress: ProgressRepository,
    private val catalog: CatalogRepository
) : ViewModel() {

    private val _state = MutableStateFlow(CollectionUiState())
    val state: StateFlow<CollectionUiState> = _state.asStateFlow()

    init {
        viewModelScope.launch {
            progress.profile.collect { profile ->
                val slots = catalog.stickers.map { sticker ->
                    StickerSlot(
                        id = sticker.id,
                        kind = sticker.kind,
                        unlocked = sticker.id in profile.stickers
                    )
                }
                _state.value = CollectionUiState(
                    slots = slots,
                    owned = slots.count { it.unlocked },
                    total = slots.size
                )
            }
        }
    }
}
