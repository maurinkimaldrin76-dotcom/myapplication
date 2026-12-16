
package com.monti.myapplication.ui.theme

import androidx.compose.ui.graphics.Color
import androidx.compose.material3.lightColorScheme
import androidx.compose.material3.darkColorScheme

// Light Theme Colors
val primaryLight = Color(0xFF3A5BA9)
val onPrimaryLight = Color(0xFFFFFFFF)
val primaryContainerLight = Color(0xFFDAE2FF)
val onPrimaryContainerLight = Color(0xFF001A43)

val secondaryLight = Color(0xFF575E71)
val onSecondaryLight = Color(0xFFFFFFFF)
val secondaryContainerLight = Color(0xFFDBE2F9)
val onSecondaryContainerLight = Color(0xFF141B2C)

val backgroundLight = Color(0xFFFAF9FF)
val onBackgroundLight = Color(0xFF191B20)
val surfaceLight = Color(0xFFFAF9FF)
val onSurfaceLight = Color(0xFF191B20)

val errorLight = Color(0xFFBA1A1A)
val onErrorLight = Color(0xFFFFFFFF)

// Dark Theme Colors
val primaryDark = Color(0xFFB1C5FF)
val onPrimaryDark = Color(0xFF002D6C)
val primaryContainerDark = Color(0xFF23447F)
val onPrimaryContainerDark = Color(0xFFDAE2FF)

val secondaryDark = Color(0xFFBFC6DC)
val onSecondaryDark = Color(0xFF293041)
val secondaryContainerDark = Color(0xFF3F4759)
val onSecondaryContainerDark = Color(0xFFDBE2F9)

val backgroundDark = Color(0xFF111318)
val onBackgroundDark = Color(0xFFE2E2E9)
val surfaceDark = Color(0xFF111318)
val onSurfaceDark = Color(0xFFE2E2E9)

val errorDark = Color(0xFFFFB4AB)
val onErrorDark = Color(0xFF690005)

// Light Color Scheme
val LightColors = lightColorScheme(
    primary = primaryLight,
    onPrimary = onPrimaryLight,
    primaryContainer = primaryContainerLight,
    onPrimaryContainer = onPrimaryContainerLight,
    secondary = secondaryLight,
    onSecondary = onSecondaryLight,
    secondaryContainer = secondaryContainerLight,
    onSecondaryContainer = onSecondaryContainerLight,
    background = backgroundLight,
    onBackground = onBackgroundLight,
    surface = surfaceLight,
    onSurface = onSurfaceLight,
    error = errorLight,
    onError = onErrorLight
)

// Dark Color Scheme
val DarkColors = darkColorScheme(
    primary = primaryDark,
    onPrimary = onPrimaryDark,
    primaryContainer = primaryContainerDark,
    onPrimaryContainer = onPrimaryContainerDark,
    secondary = secondaryDark,
    onSecondary = onSecondaryDark,
    secondaryContainer = secondaryContainerDark,
    onSecondaryContainer = onSecondaryContainerDark,
    background = backgroundDark,
    onBackground = onBackgroundDark,
    surface = surfaceDark,
    onSurface = onSurfaceDark,
    error = errorDark,
    onError = onErrorDark
)
