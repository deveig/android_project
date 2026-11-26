@file:OptIn(ExperimentalTime::class)

package com.example.foodmanager

import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.annotation.RequiresApi
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.example.foodmanager.ui.theme.DetailScreen
import com.example.foodmanager.ui.theme.UpdateScreen
import com.example.foodmanager.ui.theme.Food
import com.example.foodmanager.ui.theme.FoodManagerTheme
import com.example.foodmanager.ui.theme.FoodScreen
import com.example.foodmanager.ui.theme.FormScreen
import kotlinx.serialization.Serializable
import kotlin.time.ExperimentalTime

class MainActivity: ComponentActivity() {
    @RequiresApi(Build.VERSION_CODES.O)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            FoodManagerTheme {
                NavFood()
            }
        }
    }
}
@Serializable
data class DetailScreen(val id: String)
@Serializable
data class UpdateScreen(val id: String)
@Serializable
object FormScreen
@Serializable
object FoodScreen
@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun NavFood(){
    val navController = rememberNavController()
    val (foodArray, onFoodArray) = rememberSaveable { mutableStateOf(ArrayList<Food>()) }
    NavHost(navController = navController, startDestination = FoodScreen) {
        composable<FoodScreen> {
            FoodScreen(onNavigateToForm = {
                    navController.navigate(route = FormScreen)
                }, onNavigateToDetail = { id ->
                    navController.navigate(DetailScreen(id))
                }, foodArray = foodArray)
        }
        composable<FormScreen> { backStackEntry ->
            val form: FormScreen = backStackEntry.toRoute()
            FormScreen(form = form, onNavigateToFood = {
                navController.navigate(route = FoodScreen)
            }, foodArray, onFoodArray)
        }
        composable<DetailScreen> { backStackEntry ->
            val detail: DetailScreen = backStackEntry.toRoute()
            DetailScreen(detail.id, onNavigateToFood = {
                navController.navigate(route = FoodScreen)
            }, onNavigateToUpdate = {
                id -> navController.navigate(UpdateScreen(id))
            }, foodArray, onFoodArray)
        }
        composable<UpdateScreen> { backStackEntry ->
            val update: DetailScreen = backStackEntry.toRoute()
            UpdateScreen(update.id, onNavigateToDetail = { id ->
                navController.navigate(DetailScreen(id))
            }, foodArray = foodArray, onFoodArray = onFoodArray)
        }
    }
}