package com.example.mahincalling.ui.navigation

sealed class Screen(val route: String) {
    object Contacts : Screen("contacts")
    object Keypad : Screen("keypad")
    object History : Screen("history")
}