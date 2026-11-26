package com.example.foodmanager.ui.theme

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.DatePicker
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Text
import androidx.compose.material3.getSelectedDate
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableDoubleStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.setValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight.Companion.Bold
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import kotlin.time.Clock
import kotlin.time.ExperimentalTime

@RequiresApi(Build.VERSION_CODES.O)
@OptIn(ExperimentalTime::class, ExperimentalMaterial3Api::class)
@Composable
fun FormScreen(form: FormScreen, onNavigateToFood: () -> Unit, foodArray: ArrayList<Food>, onFoodArray: (ArrayList<Food>) -> Unit){
    val viewModel: SettingsViewModel = viewModel()
    val food by viewModel.foodSettings.collectAsStateWithLifecycle()
    Box(
        modifier = Modifier
            .verticalScroll(rememberScrollState())
            .padding(32.dp)
    ) {
    Column {
        val expiryDate = rememberDatePickerState(initialSelectedDateMillis = Clock.System.now().toEpochMilliseconds())
        val (quantity, onQuantity) = rememberSaveable { mutableIntStateOf(0) }
        val radioOptions = listOf(23.0, 4.0, -20.0)
        val (selectedOption, onOptionSelected) = rememberSaveable { mutableDoubleStateOf(radioOptions[0]) }
        var name by rememberSaveable { mutableStateOf("") }
        var icon by rememberSaveable { mutableStateOf("") }
        var dishType by rememberSaveable { mutableStateOf("") }
        Button(onClick = onNavigateToFood) { Text("All Food") }
        Text("Add Food!", fontSize = 34.sp, fontWeight = Bold)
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
            val newFoodArray: ArrayList<Food> = ArrayList()
            val newFood = Food()
            newFood.name = name
            newFood.icon = icon
            newFood.quantity = quantity
            newFood.expiryDate = expiryDate.getSelectedDate()
            newFood.storageTemperature = selectedOption
            newFood.dishType = dishType
            viewModel.updateFood(newFood)
            if(food.name.isNotEmpty()){
                newFoodArray.addAll(
                    foodArray
                )
                newFoodArray.add(newFood)
                onFoodArray(newFoodArray)
            }
            onNavigateToFood()
        }){Text("Add food")}

    }}
}

@Composable
fun RadioButtonSingleSelection(modifier: Modifier = Modifier, radioOptions: Collection<Double>, selectedOption: Double, onOptionSelected: (Double) -> Unit) {
    // Note that Modifier.selectableGroup() is essential to ensure correct accessibility behavior
    Column(modifier.selectableGroup()) {
        Text("Température de conservation")
        radioOptions.forEach { text ->
            Row(
                Modifier
                    .fillMaxWidth()
                    .height(56.dp)
                    .selectable(
                        selected = (text == selectedOption),
                        onClick = { onOptionSelected(text) },
                        role = Role.RadioButton
                    )
                    .padding(horizontal = 16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                RadioButton(
                    selected = (text == selectedOption),
                    onClick = null // null recommended for accessibility with screen readers
                )
                Text(
                    text = "${text}°C",
                    style = MaterialTheme.typography.bodyLarge,
                    modifier = Modifier.padding(start = 16.dp)
                )
            }
        }
    }
}

@Composable
fun QuantityButton(quantity: Int, onQuantity: (Int) -> Unit){
    Row(verticalAlignment = Alignment.CenterVertically){
        Text("$quantity")
        Spacer(Modifier.size(25.dp))
        Button(onClick = {
            if(quantity in 0..100) {
                if(quantity == 100){
                    onQuantity(100)
                } else {
                    onQuantity(quantity + 1)
                }
            }
        }) { Text("+") }
        Spacer(Modifier.size(25.dp))
        Button(onClick = {
            if(quantity in 0..100) {
                if(quantity == 0){
                    onQuantity(0)
                } else {
                    onQuantity(quantity - 1)
                }
            }
        }) { Text("-") }
    }
}