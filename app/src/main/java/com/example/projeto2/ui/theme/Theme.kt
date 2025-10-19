package com.example.projeto2.ui.theme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable


private val LightColors = lightColorScheme()
@Composable
fun Projeto2Theme(content: @Composable () -> Unit) { MaterialTheme(colorScheme = LightColors, typography = androidx.compose.material3.Typography(), content = content) }