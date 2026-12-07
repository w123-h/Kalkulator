package com.example.test2

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.Icon
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DarkMode
import androidx.compose.material.icons.filled.LightMode
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import com.example.test2.ui.theme.AppDimens
import com.example.test2.ui.theme.Test2Theme

/**
 * Обёртка с меню выбора режима (обычный / инженерный).
 *
 * @param darkTheme текущее состояние темы (снаружи, чтобы можно было переключать)
 * @param onToggleTheme колбэк переключения темы
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CalculatorApp() {
    var theme by rememberSaveable { mutableStateOf(false) }

    Test2Theme(darkTheme = theme) {
        Scaffold(
            modifier = Modifier.fillMaxSize(),
            topBar = {
                TopAppBar(
                    title = { Text(if (theme) "Тёмная" else "Светлая") },
                    actions = {
                        TextButton(onClick = { theme = !theme }) {
                            Icon(
                                imageVector = if (theme) Icons.Filled.LightMode
                                else Icons.Filled.DarkMode,
                                contentDescription = if (theme) "Светлая тема"
                                else "Тёмная тема"
                            )
                        }
                        TextButton(onClick = { /* menu */ }) {
                            Text("⋮", fontSize = AppDimens.MenuDotSize)
                        }
                    }
                )
            }
        ) { innerPadding ->
            CalculatorScreen(
                modifier = Modifier.padding(innerPadding),
                scientific = false
            )
        }
    }
}