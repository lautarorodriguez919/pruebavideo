package com.example.myapplication.ui.navigation

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable

sealed class Routes : NavKey{
    @Serializable
    data object Splash : Routes()
    @Serializable
    data object Menu : Routes()
    @Serializable
    data class Game(val difficulty : String, val category: String,val partidaId: Int) : Routes()
    @Serializable
    data class Result(val score: Int, val totalPreguntas: Int) : Routes()
}