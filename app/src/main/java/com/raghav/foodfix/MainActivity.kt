package com.raghav.foodfix

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import com.raghav.foodfix.data.AppDatabase
import com.raghav.foodfix.data.MealRepository
import com.raghav.foodfix.ui.MealViewModel
import com.raghav.foodfix.ui.MealViewModelFactory
import com.raghav.foodfix.ui.MealsScreen
import com.raghav.foodfix.ui.theme.FoodFixTheme
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val database = AppDatabase.getDatabase(applicationContext)
        val repository = MealRepository(database.mealDao())

        if (BuildConfig.DEBUG) {
            CoroutineScope(Dispatchers.IO).launch {
                repository.seedDebugMealsIfEmpty()
            }
        }

        val viewModelFactory = MealViewModelFactory(repository)

        setContent {
            FoodFixTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    val viewModel: MealViewModel = viewModel(factory = viewModelFactory)
                    MealsScreen(viewModel = viewModel)
                }
            }
        }
    }
}
