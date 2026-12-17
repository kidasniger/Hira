package com.hira.kidas.ui.theme

import androidx.compose.runtime.Immutable
import androidx.compose.ui.graphics.Color

/** Jetons de couleur repris de la maquette (variables CSS de .screen et .screen.dark). */
@Immutable
data class HiraColors(
    val blue: Color,
    val blueSoft: Color,
    val blueIc: Color,
    val bg: Color,
    val surface: Color,
    val t1: Color,
    val t2: Color,
    val line: Color,
    val input: Color,
    val off: Color,
    val av2Bg: Color,
    val av2Fg: Color,
    val av3Bg: Color,
    val av3Fg: Color,
    val av4Bg: Color,
    val av4Fg: Color,
    val isDark: Boolean,
)

val LightHiraColors = HiraColors(
    blue = Color(0xFF1F4FE0),
    blueSoft = Color(0xFFE7EDFC),
    blueIc = Color(0xFF1F4FE0),
    bg = Color(0xFFF5F7FA),
    surface = Color(0xFFFFFFFF),
    t1 = Color(0xFF262A31),
    t2 = Color(0xFF7A828E),
    line = Color(0xFFE8EBF1),
    input = Color(0xFFEFF2F6),
    off = Color(0xFFCDD3DC),
    av2Bg = Color(0xFFE7EDFC),
    av2Fg = Color(0xFF1F4FE0),
    av3Bg = Color(0xFFEDF0F4),
    av3Fg = Color(0xFF4A5260),
    av4Bg = Color(0xFF262A31),
    av4Fg = Color(0xFFF5F7FA),
    isDark = false,
)

val DarkHiraColors = HiraColors(
    blue = Color(0xFF1F4FE0),
    blueSoft = Color(0xFF20305A),
    blueIc = Color(0xFF9DB1F5),
    bg = Color(0xFF0E1218),
    surface = Color(0xFF171C24),
    t1 = Color(0xFFEEF1F6),
    t2 = Color(0xFF8E97A4),
    line = Color(0xFF242B38),
    input = Color(0xFF232B38),
    off = Color(0xFF333B49),
    av2Bg = Color(0xFF20305A),
    av2Fg = Color(0xFF9DB1F5),
    av3Bg = Color(0xFF242B38),
    av3Fg = Color(0xFFB4BECC),
    av4Bg = Color(0xFFB9C3D2),
    av4Fg = Color(0xFF0E1218),
    isDark = true,
)
