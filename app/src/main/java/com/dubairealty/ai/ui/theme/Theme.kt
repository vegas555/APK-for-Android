package com.dubairealty.ai.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val BluePrimary = Color(0xFF2563EB)
private val BlueSecondary = Color(0xFF22C55E)
private val Accent = Color(0xFF06B6D4)

private val LightColors: ColorScheme = lightColorScheme(
	primary = BluePrimary,
	secondary = Accent,
	tertiary = BlueSecondary
)

private val DarkColors: ColorScheme = darkColorScheme(
	primary = BluePrimary,
	secondary = Accent,
	tertiary = BlueSecondary
)

@Composable
fun DubaiRealtyTheme(
	useDarkTheme: Boolean = isSystemInDarkTheme(),
	content: @Composable () -> Unit
) {
	MaterialTheme(
		colorScheme = if (useDarkTheme) DarkColors else LightColors,
		typography = Typography,
		shapes = Shapes,
		content = content
	)
}