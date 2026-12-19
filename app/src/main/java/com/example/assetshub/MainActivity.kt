package com.example.assetshub

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.*
import androidx.compose.animation.core.tween
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            var override by rememberSaveable { mutableStateOf<Boolean?>(null) }
            val dark = override ?: isSystemInDarkTheme()
            AssetsTheme(dark) {
                CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {
                    val nav = rememberNavController()
                    NavHost(
                        navController = nav, startDestination = "home",
                        enterTransition = { fadeIn(tween(300)) + scaleIn(tween(300), initialScale = 0.94f) },
                        exitTransition = { fadeOut(tween(200)) },
                        popEnterTransition = { fadeIn(tween(300)) },
                        popExitTransition = { fadeOut(tween(200)) + scaleOut(tween(200), targetScale = 0.94f) }
                    ) {
                        composable("home") {
                            HomeScreen(dark, { override = !dark }) { nav.navigate("section/$it") }
                        }
                        composable("section/{id}", listOf(navArgument("id") { type = NavType.StringType })) {
                            SectionScreen(it.arguments!!.getString("id")!!) { nav.popBackStack() }
                        }
                    }
                }
            }
        }
    }
}
