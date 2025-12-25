// ViewModel.kt
package com.bignerdranch.android.smartcoffeeref

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch

data class CoffeeUiState(
    val drinks: List<Drink> = emptyList(),
    val recommendedDrink: Drink? = null,
    val currentTemperature: Double? = null,
    val isLoading: Boolean = false,
    val selectedDrink: Drink? = null,
    val errorMessage: String? = null,
    val city: String = "Москва",
    val weatherDescription: String? = null
)

class CoffeeViewModel : ViewModel() {
    private val _uiState = mutableStateOf(CoffeeUiState())
    val uiState = _uiState

    init {
        loadDrinks()
        loadWeather()
    }

    private fun loadDrinks() {
        // Используем drinks напрямую из DrinkRepository
        _uiState.value = _uiState.value.copy(
            drinks = DrinkRepository.drinks, // ← ИСПРАВЛЕНО
            isLoading = false
        )
    }

    private fun loadWeather() {
        _uiState.value = _uiState.value.copy(
            isLoading = true,
            errorMessage = null
        )

        viewModelScope.launch {
            try {
                // Получаем погоду с OpenWeather
                val weather = OpenWeatherApi.getCurrentWeather(_uiState.value.city)

                _uiState.value = _uiState.value.copy(
                    currentTemperature = weather.temperature,
                    weatherDescription = weather.description,
                    city = weather.city,
                    isLoading = false
                )

                // Подбираем напиток
                recommendDrinkByTemperature(weather.temperature)

            } catch (e: Exception) {
                e.printStackTrace()
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    errorMessage = "Не удалось загрузить погоду: ${e.message}",
                    currentTemperature = 20.0
                )
                recommendDrinkByTemperature(20.0)
            }
        }
    }

    private fun recommendDrinkByTemperature(temp: Double) {
        val drinks = _uiState.value.drinks

        val recommended = when {
            temp < 5 -> drinks.find { it.name.contains("Горячий шоколад", ignoreCase = true) }
                ?: drinks.minByOrNull { kotlin.math.abs(it.temperature - 70) }

            temp in 5.0..15.0 -> drinks.find { it.name.contains("Капучино", ignoreCase = true) }
                ?: drinks.minByOrNull { kotlin.math.abs(it.temperature - 65) }

            temp in 15.0..25.0 -> drinks.find { it.name.contains("Латте", ignoreCase = true) }
                ?: drinks.minByOrNull { kotlin.math.abs(it.temperature - 60) }

            temp > 25 -> drinks.find { it.name.contains("Холодный", ignoreCase = true) }
                ?: drinks.find { it.name.contains("Фраппе", ignoreCase = true) }
                ?: drinks.minByOrNull { kotlin.math.abs(it.temperature - 10) }

            else -> drinks.firstOrNull()
        }

        _uiState.value = _uiState.value.copy(
            recommendedDrink = recommended
        )
    }

    // Обновить город
    fun updateCity(city: String) {
        _uiState.value = _uiState.value.copy(city = city)
        loadWeather()
    }

    // Обновить погоду
    fun refreshWeather() {
        loadWeather()
    }

    // Выбрать напиток
    fun selectDrink(drink: Drink) {
        _uiState.value = _uiState.value.copy(
            selectedDrink = drink
        )
    }

    // Убрать выбранный напиток
    fun clearSelectedDrink() {
        _uiState.value = _uiState.value.copy(
            selectedDrink = null
        )
    }

    // Переключить избранное - ВАЖНОЕ ИСПРАВЛЕНИЕ
    fun toggleFavorite(drink: Drink) {
        // Копируем текущий selectedDrink
        val currentSelected = _uiState.value.selectedDrink

        // Обновляем drinks
        val updatedDrinks = _uiState.value.drinks.map { d ->
            if (d.name == drink.name) {
                d.copy(isFavorite = !d.isFavorite)
            } else {
                d
            }
        }

        // Обновляем UI State
        _uiState.value = _uiState.value.copy(
            drinks = updatedDrinks
        )

        // Если это выбранный напиток - обновляем и его
        if (currentSelected?.name == drink.name) {
            _uiState.value = _uiState.value.copy(
                selectedDrink = currentSelected.copy(
                    isFavorite = !currentSelected.isFavorite
                )
            )
        }
    }
}