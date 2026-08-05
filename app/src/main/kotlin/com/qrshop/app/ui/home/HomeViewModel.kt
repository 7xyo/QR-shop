package com.qrshop.app.ui.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.qrshop.app.domain.model.QrScan
import com.qrshop.app.domain.usecase.ObserveScansUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn

/** Presentation state for the home screen. */
data class HomeUiState(
    val scans: List<QrScan> = emptyList(),
    val isLoading: Boolean = true,
)

/** Exposes scan history to the home screen. */
@HiltViewModel
class HomeViewModel @Inject constructor(
    observeScans: ObserveScansUseCase,
) : ViewModel() {
    val uiState: StateFlow<HomeUiState> = observeScans()
        .map { scans -> HomeUiState(scans = scans, isLoading = false) }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = HomeUiState(),
        )
}
