package com.raghav.foodfix.data

import kotlinx.coroutines.flow.Flow

class MealRepository(private val mealDao: MealDao) {

    val allMeals: Flow<List<Meal>> = mealDao.getAllMeals()

    suspend fun addMeal(name: String) {
        if (name.isNotBlank()) {
            mealDao.insert(Meal(name = name.trim()))
        }
    }

    suspend fun deleteMeal(meal: Meal) {
        mealDao.delete(meal)
    }

    suspend fun getRandomMeal(): Meal? {
        val meals = mealDao.getAllMealsOnce()
        return meals.randomOrNull()
    }

    suspend fun seedDebugMealsIfEmpty() {
        if (mealDao.getAllMealsOnce().isEmpty()) {
            listOf(
                "Aloo Paratha",
                "Matar Paneer",
                "Dal Rice",
                "Chole Bhature",
                "Rajma Chawal"
            ).forEach { mealDao.insert(Meal(name = it)) }
        }
    }
}
