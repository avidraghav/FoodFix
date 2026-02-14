package com.raghav.foodfix.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.raghav.foodfix.data.Meal
import com.raghav.foodfix.data.MealRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class MealViewModel(private val repository: MealRepository) : ViewModel() {

    val meals: StateFlow<List<Meal>> = repository.allMeals
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    private val _randomMeal = MutableStateFlow<Meal?>(null)
    val randomMeal: StateFlow<Meal?> = _randomMeal.asStateFlow()

    private val _selectedMeal = MutableStateFlow<Meal?>(null)
    val selectedMeal: StateFlow<Meal?> = _selectedMeal.asStateFlow()

    fun addMeal(name: String) {
        viewModelScope.launch {
            repository.addMeal(name)
        }
    }

    fun deleteMeal(meal: Meal) {
        viewModelScope.launch {
            repository.deleteMeal(meal)
        }
    }

    fun getRandomSuggestion() {
        viewModelScope.launch {
            _randomMeal.value = repository.getRandomMeal()
        }
    }

    fun clearRandomSuggestion() {
        _randomMeal.value = null
    }

    fun selectMeal(meal: Meal?) {
        _selectedMeal.value = meal
    }

    fun clearSelectedMeal() {
        _selectedMeal.value = null
    }
}
