// Drink.kt
package com.bignerdranch.android.smartcaferef

import androidx.annotation.DrawableRes

data class Drink(
    val name: String,
    val description: String,
    @DrawableRes val imageResourceId: Int,
    val temperature: Int, // идеальная температура для напитка
    val isFavorite: Boolean = false
)