
package com.monti.myapplication.ui.theme

import androidx.compose.ui.graphics.Color
import androidx.compose.material3.lightColorScheme
import androidx.compose.material3.darkColorScheme

val primaryLight = Color(0xFF3A5BA9)
val onPrimaryLight = Color(0xFFFFFFFF)
val primaryContainerLight = Color(0xFFDAE2FF)

val primaryDark = Color(0xFFB1C5FF)

// Add the remaining exported colors here.

val LightColors = lightColorScheme(
    primary = primaryLight,
    onPrimary = onPrimaryLight,
    primaryContainer = primaryContainerLight
)

val DarkColors = darkColorScheme(
    primary = primaryDark
)
