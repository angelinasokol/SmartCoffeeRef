// OpenWeatherApi.kt (исправленная версия)
package com.bignerdranch.android.smartcoffeeref

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import kotlinx.coroutines.delay
import com.google.gson.Gson
import okhttp3.OkHttpClient
import okhttp3.Request
import java.util.concurrent.TimeUnit

data class CurrentWeather(
    val temperature: Double,
    val feelsLike: Double,
    val description: String,
    val city: String,
    val icon: String
)

object OpenWeatherApi {
    // ЗАКОММЕНТИРУЙ РЕАЛЬНЫЙ ЗАПРОС ПОКА, ИСПОЛЬЗУЙ МОК
    private const val USE_MOCK = true // Поставь true пока тестируешь

    suspend fun getCurrentWeather(city: String): CurrentWeather {
        return withContext(Dispatchers.IO) { // ВАЖНО: делаем в фоновом потоке
            if (USE_MOCK) {
                // Мок-данные для тестирования
                delay(1000) // Имитация задержки сети
                return@withContext mockWeather(city)
            }

            // Реальный запрос (пока закомментирован)
            /*
            val url = "https://api.openweathermap.org/data/2.5/weather?q=$city&appid=ТВОЙ_КЛЮЧ&units=metric&lang=ru"
            val request = Request.Builder().url(url).build()
            val response = OkHttpClient().newCall(request).execute()

            if (response.isSuccessful) {
                val json = response.body?.string() ?: ""
                val gson = Gson()
                // Парсинг JSON...
            } else {
                throw Exception("Ошибка сети: ${response.code}")
            }
            */

            // Пока возвращаем мок
            mockWeather(city)
        }
    }

    private fun mockWeather(city: String): CurrentWeather {
        val mockTemps = mapOf(
            "Москва" to 12.5,
            "Санкт-Петербург" to 8.3,
            "Сочи" to 25.7
        )

        val temp = mockTemps[city] ?: 20.0

        return CurrentWeather(
            temperature = temp,
            feelsLike = temp - 2.0,
            description = when {
                temp < 0 -> "❄️ Снег"
                temp < 10 -> "☁️ Облачно"
                temp < 20 -> "⛅ Переменная облачность"
                else -> "☀️ Солнечно"
            },
            city = city,
            icon = ""
        )
    }
}