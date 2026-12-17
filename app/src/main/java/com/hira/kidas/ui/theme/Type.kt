package com.hira.kidas.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

/** Trois tailles, comme la maquette : titre 20 semibold, corps 15 regular, légende 12 medium. */
object HiraType {
    val title = TextStyle(
        fontFamily = FontFamily.Default,
        fontWeight = FontWeight.SemiBold,
        fontSize = 20.sp,
        lineHeight = 26.sp,
    )
    val body = TextStyle(
        fontFamily = FontFamily.Default,
        fontWeight = FontWeight.Normal,
        fontSize = 15.sp,
        lineHeight = 22.sp,
    )
    val caption = TextStyle(
        fontFamily = FontFamily.Default,
        fontWeight = FontWeight.Medium,
        fontSize = 12.sp,
        lineHeight = 16.sp,
    )
}

val HiraMaterialTypography = Typography(
    titleLarge = HiraType.title,
    bodyLarge = HiraType.body,
    bodyMedium = HiraType.body,
    labelMedium = HiraType.caption,
    labelSmall = HiraType.caption,
)
