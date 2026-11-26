package com.example.foodmanager.ui.theme

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.font.FontWeight.Companion.Bold
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.serialization.Serializable
import kotlin.time.ExperimentalTime

@Serializable
data class DetailScreen(val id: String)
@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun DetailScreen(id: String, onNavigateToFood: () -> Unit, onNavigateToUpdate: (id: String) -> Unit, foodArray: ArrayList<Food>, onFoodArray: (ArrayList<Food>) -> Unit) {
    val food = foodArray.filter({f -> f.id == id})[0]
    Column(modifier = Modifier
        .padding(100.dp)
        .verticalScroll(rememberScrollState())) {
        Button(onClick = onNavigateToFood) { Text("All Food")}
        Spacer(Modifier.size(25.dp))
        Text("${food.icon} ${food.name}", fontSize = 34.sp, fontWeight = Bold)
        Spacer(Modifier.size(25.dp))
        Text("Quantité", fontWeight = FontWeight(700))
        Text("${food.quantity}")
        Spacer(Modifier.size(25.dp))
        Text("Date d'expiration", fontWeight = FontWeight(700))
        Text("${food.expiryDate}")
        Spacer(Modifier.size(25.dp))
        Text("Température de conservation", fontWeight = FontWeight(700))
        Text("${food.storageTemperature.toInt()}°C")
        Spacer(Modifier.size(25.dp))
        Text("Type de plat", fontWeight = FontWeight(700))
        Text(food.dishType)
        Spacer(Modifier.size(25.dp))
        Button(onClick = {
            foodArray.remove(food)
            onFoodArray(foodArray)
            onNavigateToFood()
        }) {Text("Delete")}
        Spacer(Modifier.size(25.dp))
        Button(onClick = {
            onNavigateToUpdate(id)
        }){Text("Update")}
    }
}

