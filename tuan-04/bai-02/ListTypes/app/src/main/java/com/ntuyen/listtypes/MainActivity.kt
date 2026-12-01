package com.ntuyen.listtypes

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.ntuyen.listtypes.ui.theme.ListTypesTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ListTypesTheme {
                AppNavigation()
            }
        }
    }
}

// choose -> column | lazy -> detail/{id}
@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    val openDetail: (Int) -> Unit = { id -> navController.navigate("detail/$id") }
    val goBack: () -> Unit = { navController.popBackStack() }

    NavHost(navController = navController, startDestination = "choose") {
        composable("choose") {
            ChooseScreen(
                onColumnClick = { navController.navigate("column") },
                onLazyClick = { navController.navigate("lazy") }
            )
        }
        composable("column") {
            ColumnListScreen(onItemClick = openDetail, onBack = goBack)
        }
        composable("lazy") {
            LazyListScreen(onItemClick = openDetail, onBack = goBack)
        }
        composable(
            route = "detail/{id}",
            arguments = listOf(navArgument("id") { type = NavType.IntType })
        ) { entry ->
            val id = entry.arguments?.getInt("id") ?: 1
            DetailScreen(item = getItem(id), onBack = goBack)
        }
    }
}
