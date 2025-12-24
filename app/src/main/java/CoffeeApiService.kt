package com.bignerdranch.android.smartcoffeeref

import retrofit2.Retrofit
import retrofit2.converter.moshi.MoshiConverterFactory
import retrofit2.http.GET
import retrofit2.http.Query

// Интерфейс для API запросов
interface CoffeeApiService {

    // Получить все напитки
    @GET("drinks")
    suspend fun getDrinks(
        @Query("sort") sortBy: String? = null, // например "name", "temperature"
        @Query("order") order: String? = "asc" // "asc" или "desc"
    ): ApiDrinksResponse

    // Получить напитки по категории
    @GET("drinks")
    suspend fun getDrinksByCategory(
        @Query("category") category: String
    ): ApiDrinksResponse
}

// Объект для создания Retrofit клиента
object CoffeeApi {

    // БАЗОВЫЙ URL - замени на реальный адрес своего API
    // Для тестирования можно использовать мок-сервер
    private const val BASE_URL = "https://api.coffee.example.com/v1/"

    // Создаём Retrofit экземпляр
    val service: CoffeeApiService by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(MoshiConverterFactory.create())
            .build()
            .create(CoffeeApiService::class.java)
    }
}