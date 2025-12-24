package com.bignerdranch.android.smartcoffeeref

import com.bignerdranch.android.smartcoffeeref.Drink
import com.bignerdranch.android.smartcoffeeref.R

object DrinkRepository {
    val drinks = listOf(
        Drink(
            name = "Эспрессо",
            description = "Крепкий черный кофе, приготовленный под давлением",
            imageResourceId = R.drawable.espresso,
            temperature = 85
        ),
        Drink(
            name = "Капучино",
            description = "Кофе с молочной пенкой и молоком",
            imageResourceId = R.drawable.cappuccino,
            temperature = 75
        ),
        Drink(
            name = "Латте",
            description = "Кофе с большим количеством молока",
            imageResourceId = R.drawable.latte,
            temperature = 70
        ),
        Drink(
            name = "Американо",
            description = "Эспрессо, разбавленный горячей водой",
            imageResourceId = R.drawable.americano,
            temperature = 80
        ),
        Drink(
            name = "Мокко",
            description = "Кофе с шоколадом и молоком",
            imageResourceId = R.drawable.mocha,
            temperature = 65
        ),
        Drink(
            name = "Холодный кофе",
            description = "Освежающий холодный кофе со льдом",
            imageResourceId = R.drawable.iced_coffee,
            temperature = 10
        ),
        Drink(
            name = "Фраппе",
            description = "Холодный кофейный коктейль",
            imageResourceId = R.drawable.frappe,
            temperature = 5
        ),
        Drink(
            name = "Горячий шоколад",
            description = "Теплый шоколадный напиток",
            imageResourceId = R.drawable.hot_chocolate,
            temperature = 65
        ),
        Drink(
            name = "Чай",
            description = "Ароматный чай на выбор",
            imageResourceId = R.drawable.tea,
            temperature = 80
        ),
        Drink(
            name = "Смузи",
            description = "Фруктовый смузи",
            imageResourceId = R.drawable.smoothie,
            temperature = 15
        )
    )

    fun getRecommendedDrink(currentTemp: Int): Drink {
        return drinks.minByOrNull { drink ->
            kotlin.math.abs(drink.temperature - currentTemp)
        } ?: drinks.first()
    }
}