package com.example.foodmanager.ui.theme

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.DatePicker
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.getSelectedDate
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableDoubleStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight.Companion.Bold
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.serialization.Serializable
import kotlin.time.ExperimentalTime

@Serializable
data class UpdateScreen(val id: String)

@RequiresApi(Build.VERSION_CODES.O)
@OptIn(ExperimentalTime::class, ExperimentalMaterial3Api::class)
@Composable
fun UpdateScreen(id: String, onNavigateToDetail: (id: String) -> Unit, foodArray: ArrayList<Food>, onFoodArray: (ArrayList<Food>) -> Unit) {
    val food = foodArray.filter { f -> f.id == id }[0]
    Box(
        modifier = Modifier
            .verticalScroll(rememberScrollState())
            .padding(32.dp)
    ) {
        Column {
            val expiryDate = rememberDatePickerState(initialSelectedDateMillis = food.expiryDate?.toEpochDay()?.times(24*3600*1000))
            val (quantity, onQuantity) = rememberSaveable { mutableIntStateOf(food.quantity) }
            val radioOptions = listOf(23.0, 4.0, -20.0)
            val (selectedOption, onOptionSelected) = rememberSaveable { mutableDoubleStateOf(food.storageTemperature) }
            var name by rememberSaveable { mutableStateOf(food.name) }
            var icon by rememberSaveable { mutableStateOf(food.icon) }
            var dishType by rememberSaveable { mutableStateOf(food.dishType) }
            Button(onClick = { onNavigateToDetail(id) }) { Text("Back to Food") }
            Text("${food.icon} ${food.name}", fontSize = 34.sp, fontWeight = Bold)
            Spacer(Modifier.size(25.dp))
            OutlinedTextField(
                value = name,
                onValueChange = { name = it },
                label = { Text("Nom") }
            )
            Spacer(Modifier.size(25.dp))
            OutlinedTextField(
                value = icon,
                onValueChange = { icon = it },
                label = { Text("emoji") }
            )
            Spacer(Modifier.size(25.dp))
            QuantityButton(quantity, onQuantity)
            Spacer(Modifier.size(25.dp))
            RadioButtonSingleSelection(Modifier.padding(15.dp), radioOptions, selectedOption, onOptionSelected)
            Spacer(Modifier.size(25.dp))
            DatePicker(expiryDate)
            Spacer(Modifier.size(25.dp))
            OutlinedTextField(
                value = dishType,
                onValueChange = { dishType = it },
                label = { Text("Type de plat") }
            )
            Spacer(Modifier.size(25.dp))
            Button(onClick = {
                foodArray.forEach {
                    if (food.id == id) {
                        food.name = name
                        food.icon = icon
                        food.quantity = quantity
                        food.expiryDate = expiryDate.getSelectedDate()
                        food.storageTemperature = selectedOption
                        food.dishType = dishType
                    }
                }
                onFoodArray(foodArray)
                onNavigateToDetail(id)
            }){Text("Update food")}

        }}
}