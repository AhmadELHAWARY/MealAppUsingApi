package com.example.mealappusingapi

sealed class UiState {
    object Loading : UiState()
    data class Success(val categories: List<Category>) : UiState()
    data class Error(val message: String) : UiState()
}