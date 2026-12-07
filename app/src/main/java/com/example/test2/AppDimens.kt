package com.example.test2

import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

/** Все размеры калькулятора — только здесь. */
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
