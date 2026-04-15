package com.example.myapplication.ui.game

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import java.util.UUID

@Composable
fun GameScreen(difficulty: String,category:String,partidaId: Int, onGameFinished: (Int,Int) -> Unit){

    val viewModel: GameViewModel = viewModel(
        key = "$difficulty-$category-$partidaId",
        factory = viewModelFactory{
            initializer { GameViewModel(difficulty,category) }
        })

    val rondaActual by viewModel.rondaActual.collectAsStateWithLifecycle()
    val puntuacion by viewModel.puntuacion.collectAsStateWithLifecycle()
    val tiempoRestante by viewModel.tiempoRestante.collectAsStateWithLifecycle()
    val juegoTerminado by viewModel.juegoTerminado.collectAsStateWithLifecycle()
    val preguntaActual by viewModel.preguntaActual.collectAsStateWithLifecycle()
    val respuestasMezcladas by viewModel.respuestasMezcladas.collectAsStateWithLifecycle()
    val totalPreguntas by viewModel.totalPreguntas.collectAsStateWithLifecycle()

    LaunchedEffect(juegoTerminado){
        if(juegoTerminado){
            onGameFinished(puntuacion, totalPreguntas)
        }
    }
    if(preguntaActual != null){
        Column(
            modifier = Modifier.fillMaxSize().padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ){
            Text(
                text = "Ronda ${rondaActual + 1} / $totalPreguntas",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = preguntaActual!!.pregunta,
                fontSize = 20.sp,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(24.dp))

            respuestasMezcladas.chunked(2).forEach { fila ->
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    fila.forEach { respuesta ->
                        Button(
                            onClick = { viewModel.responder(respuesta) },
                            modifier = Modifier.weight(1f)
                        ) {
                            Text(text = respuesta, textAlign = TextAlign.Center)
                        }
                    }
                }
                Spacer(modifier = Modifier.height(8.dp))
            }

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = "⏱ $tiempoRestante s",
                fontSize = 18.sp,
                color = if (tiempoRestante <= 3) Color.Red else Color.Gray
            )

            LinearProgressIndicator(
                progress = { tiempoRestante / 10f },
                modifier = Modifier.fillMaxWidth().padding(top = 8.dp)
            )

        }

    }

}