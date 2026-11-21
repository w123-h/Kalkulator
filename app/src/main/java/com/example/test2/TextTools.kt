package com.example.test2

import android.text.TextUtils
import kotlin.math.round

/**
 * Работа с текстом на стандартных API Android/Kotlin.
 * Чистая арифметика остаётся в [CalculatorMath].
 */
object TextTools {

    /** Проверка на null или пустую строку (android.text.TextUtils). */
    fun isEmpty(value: String?): Boolean = TextUtils.isEmpty(value)

    /** Пустая строка или только пробелы (android.text.TextUtils). */
    fun isBlank(value: String?): Boolean = TextUtils.getTrimmedLength(value) == 0

    /** Строка -> число: запятая заменяется на точку (kotlin.text). */
    fun parseNumber(value: String?): Double =
        value?.replace(',', '.')?.toDoubleOrNull() ?: 0.0

    /** Внутренний код операции -> отображаемый символ. */
    fun symbolOf(op: String): String = when (op) {
        "*" -> "×"
        "/" -> "÷"
        "^" -> "^"
        else -> op
    }

    /** Число -> строка: целые без ".0", дробные — с запятой. */
    fun formatNumber(value: Double): String {
        if (value.isNaN() || value.isInfinite()) return "Ошибка"
        return if (value % 1.0 == 0.0) value.toLong().toString()
        else value.toString().replace('.', ',')
    }

    /** Результат вычисления с округлением до 10 знаков. */
    fun formatResult(value: Double): String {
        if (value.isNaN() || value.isInfinite()) return "Ошибка"
        val rounded = round(value * 1e10) / 1e10
        return formatNumber(rounded)
    }
}
