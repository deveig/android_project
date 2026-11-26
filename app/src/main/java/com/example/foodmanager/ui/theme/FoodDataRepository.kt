package com.example.foodmanager.ui.theme

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.dataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore: DataStore<FoodSettings> by dataStore(
    fileName = "settings.json",
    serializer = SettingsSerializer()
)
class FoodDataRepository(private val context: Context) {
    fun foodSettingsFlow(): Flow<Food> =
        context.dataStore.data.map { settings ->
            settings.newFood
        }
    suspend fun updateFood(updatedFood: Food) =
        context.dataStore.updateData { settings ->
            settings.copy(newFood = updatedFood)
        }
}