package com.example.cronometrobasico.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navigation
import com.example.cronometrobasico.viewModels.CronosViewModel
import com.example.cronometrobasico.views.HomeView
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavType
import androidx.navigation.navArgument
import com.example.cronometrobasico.viewModels.CronometroViewModel
import com.example.cronometrobasico.views.AddView
import com.example.cronometrobasico.views.EditView


@Composable
fun NavManager() {
    val navController = rememberNavController()
    NavHost(
        navController = navController,
        startDestination = "CronoGraph"
    ) {
        navigation(
            route = "CronoGraph",
            startDestination = "Home"
        ) {
            composable(route = "Home") { navBackStackEntry ->
                val parentEntry = remember(navBackStackEntry) {
                    navController.getBackStackEntry("CronoGraph")
                }
                val cronosViewModel: CronosViewModel = hiltViewModel(parentEntry)
                HomeView(navController = navController, cronosViewModel = cronosViewModel)
            }

            composable(route = "AddView") {navBackStackEntry ->
                val parentEntry = remember(navBackStackEntry){
                    navController.getBackStackEntry("CronoGraph")
                }
                val cronometroViewModel: CronometroViewModel = hiltViewModel(parentEntry)
                val cronosViewModel: CronosViewModel = hiltViewModel(parentEntry)
                AddView(navController = navController, cronometroViewModel= cronometroViewModel, cronosViewModel = cronosViewModel)
            }
//------------------------EditView------------------------------
            composable(
                route = "EditView/{id}",
                arguments = listOf(
                    navArgument("id"){type = NavType.LongType}
                )
            ) {navBackStackEntry ->
                val parentEntry = remember(navBackStackEntry) {
                    navController.getBackStackEntry("CronoGraph")
                }
                val cronosViewModel: CronosViewModel = hiltViewModel(parentEntry)
                val cronometroViewModel: CronometroViewModel = hiltViewModel(parentEntry)
                val id = navBackStackEntry.arguments?.getLong("id") ?: 0

                EditView(
                    navController = navController,
                    cronosViewModel = cronosViewModel,
                    cronometroViewModel = cronometroViewModel,
                    id = id
                )

            }


        }
    }
}



