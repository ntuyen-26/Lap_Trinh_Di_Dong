package com.ntuyen.uthnavigation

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
import com.ntuyen.uthnavigation.ui.theme.UTHNavigationTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            UTHNavigationTheme {
                AppNavigation()
            }
        }
    }
}

// 3 màn hình: root -> list -> detail/{index}
@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = "root") {

        // Root -> List: bấm PUSH
        composable("root") {
            RootScreen(onPushClick = { navController.navigate("list") })
        }

        // List -> Detail: bấm một dòng, truyền số thứ tự sang Detail
        // List -> Root: bấm nút back
        composable("list") {
            ListScreen(
                onItemClick = { index -> navController.navigate("detail/$index") },
                onBack = { navController.popBackStack() }
            )
        }

        // Detail -> List: bấm nút back
        // Detail -> Root: bấm BACK TO ROOT
        composable(
            route = "detail/{index}",
            arguments = listOf(navArgument("index") { type = NavType.IntType })
        ) { backStackEntry ->
            val index = backStackEntry.arguments?.getInt("index") ?: 1
            DetailScreen(
                index = index,
                onBack = { navController.popBackStack() },
                onBackToRoot = {
                    // Quay thẳng về root, bỏ qua màn List
                    navController.popBackStack("root", inclusive = false)
                }
            )
        }
    }
}
