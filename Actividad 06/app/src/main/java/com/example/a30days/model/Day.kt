package com.example.a30days.model

import androidx.annotation.DrawableRes

/**
 * Modelo de datos para representar un día del programa de bienestar
 */
data class Day(
    val id: Int,
    val title: Int,
    val description: Int,
    @DrawableRes val imageRes: Int
)