package com.droidunplugged.composesharedviewmodelsample.nav

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.navigation
import com.droidunplugged.composesharedviewmodelsample.screens.LoginScreen
import com.droidunplugged.composesharedviewmodelsample.screens.RegisterScreen
import com.droidunplugged.composesharedviewmodelsample.viewmodel.AuthSharedViewModel

@Composable
fun NavGraph(navController: NavHostController, modifier: Modifier) {
    NavHost(navController = navController, startDestination = "auth_graph") {
        navigation(
            startDestination = "login",
            route = "auth_graph"
        ) {
            composable("login") { backStackEntry ->
                val parentEntry = remember(backStackEntry) {
                    navController.getBackStackEntry("auth_graph")
                }
                val authViewModel: AuthSharedViewModel = viewModel(parentEntry)
                LoginScreen(navController, authViewModel)
            }
            composable("register") { backStackEntry ->
                val parentEntry = remember(backStackEntry) {
                    navController.getBackStackEntry("auth_graph")
                }
                val authViewModel: AuthSharedViewModel = viewModel(parentEntry)
                RegisterScreen(navController, authViewModel)
            }
        }
    }
}
