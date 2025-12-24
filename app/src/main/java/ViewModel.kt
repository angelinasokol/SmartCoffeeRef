// CoffeeViewModel.kt
package com.bignerdranch.android.smartcoffeeref

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.bignerdranch.android.smartcoffeeref.Drink
import com.bignerdranch.android.smartcoffeeref.DrinkRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class CoffeeUiState(
    val drinks: List<Drink> = emptyList(),
    val recommendedDrink: Drink? = null,
    val currentTemperature: Int = 20,
    val isLoading: Boolean = false,
    val selectedDrink: Drink? = null
)

class CoffeeViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(CoffeeUiState())
    val uiState: StateFlow<CoffeeUiState> = _uiState.asStateFlow()

    init {
        loadDrinks()
        updateWeather(20) // начальная температура
    }

    private fun loadDrinks() {
        _uiState.update { currentState ->
            currentState.copy(
                drinks = DrinkRepository.drinks,
                isLoading = false
            )
        }
    }

    fun updateWeather(temperature: Int) {
        _uiState.update { currentState ->
            currentState.copy(
                currentTemperature = temperature,
                recommendedDrink = DrinkRepository.getRecommendedDrink(temperature)
            )
        }
    }

    fun selectDrink(drink: Drink) {
        _uiState.update { currentState ->
            currentState.copy(
                selectedDrink = drink
            )
        }
    }

    fun clearSelectedDrink() {
        _uiState.update { currentState ->
            currentState.copy(
                selectedDrink = null
            )
        }
    }

    fun toggleFavorite(drink: Drink) {
        viewModelScope.launch {
            // В реальном приложении здесь была бы база данных
            _uiState.update { currentState ->
                val updatedDrinks = currentState.drinks.map { d ->
                    if (d.name == drink.name) {
                        d.copy(isFavorite = !d.isFavorite)
                    } else {
                        d
                    }
                }
                currentState.copy(drinks = updatedDrinks)
            }
        }
    }
}