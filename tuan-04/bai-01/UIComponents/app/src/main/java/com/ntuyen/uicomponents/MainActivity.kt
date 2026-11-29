package com.ntuyen.uicomponents

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.ntuyen.uicomponents.ui.theme.UIComponentsTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            UIComponentsTheme {
                AppNavigation()
            }
        }
    }
}

// Navigation: quản lý việc chuyển giữa các màn hình
// ready  ->  list  ->  detail/{id}
@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = "ready") {

        composable("ready") {
            ReadyScreen(
                onReadyClick = {
                    navController.navigate("list") {
                        // Xoá màn Ready khỏi back stack, bấm Back ở list sẽ thoát app
                        popUpTo("ready") { inclusive = true }
                    }
                }
            )
        }

        composable("list") {
            ComponentListScreen(
                onItemClick = { id -> navController.navigate("detail/$id") }
            )
        }

        composable("detail/{id}") { backStackEntry ->
            val id = backStackEntry.arguments?.getString("id") ?: ""
            DetailScreen(
                id = id,
                onBack = { navController.popBackStack() }
            )
        }
    }
}
