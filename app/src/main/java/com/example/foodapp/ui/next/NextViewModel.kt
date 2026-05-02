package com.example.foodapp.ui.next

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

data class NextUiState(
    val title: String = "You are on the next screen",
)

class NextViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(NextUiState())
    val uiState: StateFlow<NextUiState> = _uiState.asStateFlow()
}
