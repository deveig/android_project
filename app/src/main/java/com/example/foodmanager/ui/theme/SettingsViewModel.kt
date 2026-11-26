package com.example.foodmanager.ui.theme

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class SettingsViewModel(
    application: Application)
: AndroidViewModel(application) {
    private val foodRepository: FoodDataRepository = FoodDataRepository(application)
    // Expose the DataStore flow as a StateFlow for Compose
    val foodSettings: StateFlow<Food> = foodRepository.foodSettingsFlow()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = Food()
        )

    fun updateFood(newValue: Food) {
        viewModelScope.launch {
            foodRepository.updateFood(newValue)
        }
    }
}