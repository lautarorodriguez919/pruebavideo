package com.example.myapplication.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import com.example.myapplication.ui.splash.SplashScreen
import com.example.myapplication.ui.game.GameScreen
import com.example.myapplication.ui.menu.MenuScreen
import com.example.myapplication.ui.result.ResultScreen

@Composable
fun NavigationWrapper(){
    val backStack = rememberNavBackStack(Routes.Splash)
    NavDisplay(
        backStack = backStack,
        onBack = {backStack.removeLastOrNull()},
        entryProvider = entryProvider{
            entry<Routes.Splash>{
                SplashScreen(
                    onSplashScreenFinish = {
                        backStack.removeLastOrNull()
                        backStack.add(Routes.Menu)
                    }
                )
            }
            entry<Routes.Menu>{
                MenuScreen {difficulty, category, partidaId ->
                    backStack.add(Routes.Game(difficulty, category, partidaId))
                }
            }
            entry<Routes.Game> { key ->
                GameScreen(
                    difficulty = key.difficulty,
                    category = key.category,
                    partidaId = key.partidaId,
                    onGameFinished = { score,total ->
                        backStack.removeLastOrNull()
                        backStack.add(Routes.Result(score,total))
                    }
                )
            }
            entry<Routes.Result> { key ->
                ResultScreen(
                    score = key.score,
                    totalPreguntas = key.totalPreguntas
                ) {
                    while (backStack.isNotEmpty()) {
                        backStack.removeLastOrNull()
                    }
                    backStack.add(Routes.Menu)
                }
            }
        }
    )
}