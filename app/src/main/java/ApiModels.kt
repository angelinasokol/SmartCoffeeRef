package com.bignerdranch.android.smartcoffeeref

import com.squareup.moshi.Json
import com.squareup.moshi.JsonClass

// Ответ от API с напитками
@JsonClass(generateAdapter = true)
data class ApiDrinksResponse(
    @Json(name = "drinks")
    val drinks: List<ApiDrink>
)

// Напиток из API (должен соответствовать JSON)
@JsonClass(generateAdapter = true)
data class ApiDrink(
    @Json(name = "id")
    val id: String,

    @Json(name = "name")
    val name: String,

    @Json(name = "description")
    val description: String,

    @Json(name = "temperature")
    val temperature: Int,

    @Json(name = "image_url")
    val imageUrl: String,

    @Json(name = "category")
    val category: String? = null,

    @Json(name = "is_favorite")
    val isFavorite: Boolean = false
)