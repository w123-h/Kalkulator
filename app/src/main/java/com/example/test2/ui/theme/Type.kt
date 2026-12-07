package com.example.test2.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// Набор стилей оформления материалов для начала
val Typography = Typography(
    bodyLarge = TextStyle(
        fontFamily = FontFamily.Default,
        fontWeight = FontWeight.Normal,
        fontSize = 16.sp,
        lineHeight = 24.sp,
        letterSpacing = 0.5.sp
    )
    /* Другие стили текста по умолчанию для переопределения
    titleLarge = TextStyle(
        fontFamily = FontFamily.Default,
        fontWeight = FontWeight.Normal,
        fontSize = 22.sp,
        lineHeight = 28.sp,
        letterSpacing = 0.sp
    ),
    labelSmall = TextStyle(
        fontFamily = FontFamily.Default,
        fontWeight = FontWeight.Medium,
        fontSize = 11.sp,
        lineHeight = 16.sp,
        letterSpacing = 0.5.sp
    )
    */
)

/** Все размеры калькулятора. */
object AppDimens {
    // Экран
    val HorizontalPaddingPortrait = 16.dp
    val HorizontalPaddingLandscape = 24.dp
    val VerticalPaddingPortrait = 16.dp
    val VerticalPaddingLandscape = 8.dp
    val RowSpacingLandscape = 16.dp
    val Spacing = 8.dp
    val SpacerSmall = 4.dp

    // Кнопки
    val ButtonHeightPortrait = 64.dp
    val ButtonHeightLandscape = 48.dp
    val ButtonCorner = 16.dp
    val NoPadding = 0.dp

    // Текст
    val ButtonFontSize: TextUnit = 24.sp
    val OperationFontSize: TextUnit = 24.sp
    val MenuDotSize: TextUnit = 24.sp
    val HistoryFontSize: TextUnit = 16.sp
    val DisplayFontSizePortrait: TextUnit = 56.sp
    val DisplayFontSizeLandscape: TextUnit = 40.sp
}