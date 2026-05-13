package com.example.vidyavahini

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument

@Composable
fun AppNavigation() {

    val navController =
        rememberNavController()

    NavHost(

        navController = navController,

        startDestination = "splash"

    ) {

        // SPLASH SCREEN
        composable("splash") {

            SplashScreen(
                navController
            )
        }

        // LOGIN SCREEN
        composable("login") {

            LoginScreen(
                navController
            )
        }

        // CREATE ACCOUNT SCREEN
        composable("create_account") {

            CreateAccountScreen(
                navController
            )
        }

        // ROUTE SELECTION SCREEN
        composable("routes") {

            RouteSelectionScreen(
                navController
            )
        }

        // DASHBOARD SCREEN
        composable(

            route =
                "dashboard/{routeName}",

            arguments = listOf(

                navArgument("routeName") {

                    type = NavType.StringType
                }
            )
        ) {

            val routeName =

                it.arguments
                    ?.getString("routeName")
                    ?: ""

            DashboardScreen(

                routeName = routeName,

                navController = navController
            )
        }

        // MAP SCREEN
        composable(

            route =
                "map/{routeName}",

            arguments = listOf(

                navArgument("routeName") {

                    type = NavType.StringType
                }
            )
        ) {

            val routeName =

                it.arguments
                    ?.getString("routeName")
                    ?: ""

            MapScreen(

                routeName = routeName,

                navController = navController
            )
        }

        // PING SCREEN
        composable(

            route =
                "ping/{routeName}",

            arguments = listOf(

                navArgument("routeName") {

                    type = NavType.StringType
                }
            )
        ) {

            val routeName =

                it.arguments
                    ?.getString("routeName")
                    ?: ""

            PingScreen(

                routeName = routeName,

                navController = navController
            )
        }

        // REPORT / ALERT SCREEN
        composable(

            route =
                "report/{routeName}",

            arguments = listOf(

                navArgument("routeName") {

                    type = NavType.StringType
                }
            )
        ) {

            val routeName =

                it.arguments
                    ?.getString("routeName")
                    ?: ""

            ReportScreen(

                navController = navController,

                routeName = routeName
            )
        }

        // PROFILE SCREEN
        composable("profile") {

            ProfileScreen(
                navController
            )
        }
    }
}