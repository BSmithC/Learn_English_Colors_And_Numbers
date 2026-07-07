package com.capellan.learnenglish.data

import androidx.compose.ui.graphics.Color

class ColorModel (
    val nameEs: String,
    val nameEn: String,
    val colorValue: Color,
)

object ColorProvider {
    val colorsList = listOf(
        ColorModel("Rojo", "Red", Color(0xFFEF5350)),
        ColorModel("Azul", "Blue", Color(0xFF42A5F5)),
        ColorModel("Amarillo", "Yellow", Color(0xFFFFEE58)),
        ColorModel("Verde", "Green", Color(0xFF66BB6A)),
        ColorModel("Negro", "Black", Color(0xFF212121)),
        ColorModel("Blanco", "White", Color(0xFFFFFFFF)),
        ColorModel("Naranja", "Orange", Color(0xFFFF9800)),
        ColorModel("Morado", "Purple", Color(0xFFAB47BC)),
        ColorModel("Rosado", "Pink", Color(0xFFEC407A)),
        ColorModel("Marrón", "Brown", Color(0xFF8D6E63))
    )
}