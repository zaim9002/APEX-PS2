package com.armsx2.ui

import androidx.compose.runtime.mutableStateOf
import androidx.compose.ui.graphics.Color

object Colors {
    val pasx2_blue = Color(0xFF9B5CFF)

    val bg900 = Color(0xFF090611)
    val surfaceColor = Color(0xFF171020)
    val surfaceDarkColor = Color(0xFF100B18)
    val surfaceDarkerColor = Color(0xFF08050D)

    val secondaryColor = pasx2_blue
    val secondarySurfaceColor = Color(0xFF251536)

    val surface = mutableStateOf(surfaceColor)
    val surfaceDark = mutableStateOf(surfaceDarkColor)
    val surfaceDarker = mutableStateOf(surfaceDarkerColor)
    val secondary = mutableStateOf(secondaryColor)
    val secondarySurface = mutableStateOf(secondarySurfaceColor)

    val green = Color(0xFF00FF1A)
    val purple = Color(0xFFB66CFF)
    val red = Color(0xFFFF3333)
    val orange = Color(0xFFFF9900)
    val yellow = Color(0xFFFFF500)
    val cyan = Color(0xFF00FFE0)
    val blue = Color(0xFF0038FF)
    val pink = Color(0xFFFF00FF)
}
