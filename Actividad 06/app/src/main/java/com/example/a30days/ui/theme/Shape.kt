package com.example.a30days.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Shapes
import androidx.compose.ui.unit.dp

/**
 * Material Design 3 Shape System
 * Define diferentes niveles de redondez para diferentes componentes
 */
val Shapes = Shapes(
    // Extra Small - Chips, badges
    extraSmall = RoundedCornerShape(4.dp),
    
    // Small - Buttons, text fields
    small = RoundedCornerShape(8.dp),
    
    // Medium - Cards, dialogs
    medium = RoundedCornerShape(12.dp),
    
    // Large - Sheets, large components
    large = RoundedCornerShape(16.dp),
    
    // Extra Large - Navigation drawer, major containers
    extraLarge = RoundedCornerShape(28.dp)
)

/**
 * Custom shapes para componentes específicos
 */
object CustomShapes {
    val projectCard = RoundedCornerShape(16.dp)
    val expandedCard = RoundedCornerShape(
        topStart = 16.dp,
        topEnd = 16.dp,
        bottomStart = 24.dp,
        bottomEnd = 24.dp
    )
    val topAppBar = RoundedCornerShape(
        bottomStart = 0.dp,
        bottomEnd = 0.dp
    )
}