package com.example.foodmanager.ui.theme

import android.annotation.SuppressLint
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
import androidx.compose.ui.text.font.FontWeight.Companion.Bold
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.serialization.Serializable
import java.time.LocalDate

@Serializable
object FormScreen
@SuppressLint("MutableCollectionMutableState")
@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun FoodScreen(onNavigateToForm: () -> Unit, onNavigateToDetail: (id: String) -> Unit, foodArray: ArrayList<Food>) {
    Column(modifier = Modifier
        .padding(100.dp)
        .verticalScroll(rememberScrollState())) {
        Text("My Food!", fontSize = 34.sp, fontWeight = Bold)
        Spacer(Modifier.size(25.dp))
        if(foodArray.isNotEmpty()) {
            for (food in foodArray) {
                Button(onClick = { onNavigateToDetail(food.id) }) {
                    Text("${food.quantity} ${food.name} \t ${getExpiryDateStatus(food)}", modifier = Modifier.padding(2.dp))
                }
            }
        }
        Button(onClick = onNavigateToForm) { Text("+")}
    }
}

@RequiresApi(Build.VERSION_CODES.O)
private fun getExpiryDateStatus(food: Food): String {
    return if(food.expiryDate?.minusDays(3)!!.isBefore(LocalDate.now())) {
        "⚠️"
    } else {
        "✅"
    }
}