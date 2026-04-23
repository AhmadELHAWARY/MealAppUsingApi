package com.example.mealappusingapi
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch

class MealViewModel : ViewModel() {
    var state = mutableStateOf<UiState>(UiState.Loading)
        private set

    init {
        fetchCategories()
    }

    fun fetchCategories() {
        viewModelScope.launch {
            state.value = UiState.Loading
            try {
                val response = RetrofitInstance.api.getCategories()

                if (response.categories.isNotEmpty()) {
                    state.value = UiState.Success(response.categories)
                } else {
                    state.value = UiState.Error("No data found")
                }
            } catch (e: Exception) {
                state.value = UiState.Error(e.localizedMessage ?: "Connection Error")
            }
        }
    }
}