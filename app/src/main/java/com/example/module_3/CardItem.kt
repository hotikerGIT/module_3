package com.example.module_3

import androidx.annotation.DrawableRes

data class CardItem(
    @DrawableRes val imageResource: Int,
    val title: String,
    val description: String
)