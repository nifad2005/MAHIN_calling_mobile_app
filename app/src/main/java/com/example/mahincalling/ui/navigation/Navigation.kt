package com.example.mahincalling.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.mahincalling.ui.contacts.ContactsScreen
import com.example.mahincalling.ui.history.HistoryScreen
import com.example.mahincalling.ui.keypad.KeypadScreen

@Composable
fun Navigation(navController: NavHostController, modifier: Modifier = Modifier) {
    NavHost(navController = navController, startDestination = Screen.Contacts.route, modifier = modifier) {
        composable(Screen.Contacts.route) {
            ContactsScreen()
        }
        composable(Screen.Keypad.route) {
            KeypadScreen()
        }
        composable(Screen.History.route) {
            HistoryScreen()
        }
    }
}