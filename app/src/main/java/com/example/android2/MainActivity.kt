package com.example.android2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.android2.ui.theme.DetailScreen
import com.example.android2.ui.theme.GifScreen
import com.example.android2.ui.theme.Android2Theme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Android2Theme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    val navController = rememberNavController()
                    NavHost(navController = navController, startDestination = "gif_list") {
                        composable("gif_list") {
                            GifScreen(navController = navController)
                        }
                        composable("detail/{gifId}") { backStackEntry ->
                            val gifId = backStackEntry.arguments?.getString("gifId") ?: ""
                            DetailScreen(navController = navController, gifId = gifId)
                        }
                    }
                }
            }
        }
    }
}