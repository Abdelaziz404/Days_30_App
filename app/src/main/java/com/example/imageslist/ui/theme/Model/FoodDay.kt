package com.example.imageslist.ui.theme.model

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes

data class FoodDay(
    @StringRes val day: Int,
    @StringRes val foodDay: Int,
    @DrawableRes val foodImage: Int
)
