package com.example.module_3.ui.theme

import com.example.module_3.R
import androidx.compose.material3.Typography
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight

val Roboto = FontFamily(
    Font(R.font.roboto_regular, FontWeight.Normal),
    Font(R.font.roboto_italic, FontWeight.Normal, FontStyle.Italic)
)

val AppTypography = Typography(
    bodyLarge = Typography().bodyLarge.copy(fontFamily = Roboto),
    bodyMedium = Typography().bodyMedium.copy(fontFamily = Roboto),
    bodySmall = Typography().bodySmall.copy(fontFamily = Roboto),
    titleLarge = Typography().titleLarge.copy(fontFamily = Roboto),
    titleMedium = Typography().titleMedium.copy(fontFamily = Roboto),
    titleSmall = Typography().titleSmall.copy(fontFamily = Roboto)
)