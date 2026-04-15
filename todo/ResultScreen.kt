package com.example.myapplication.ui.result

import android.content.Intent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun ResultScreen(score: Int, totalPreguntas: Int, onReturnToMenu: () -> Unit){
    val context = LocalContext.current
    Column(
        modifier = Modifier.fillMaxSize().padding(32.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ){
        Text(
            text = "Resultado",
            fontSize = 32.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(32.dp))

        Text(
            text = "Puntuacion: $score / $totalPreguntas",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(32.dp))

        Text(
            text = when{
                score>=8 -> "Excelente"
                score>=5 -> "Bien hecho"
                else -> "Se puede mejorar"
            }
        )

        Spacer(modifier = Modifier.height(32.dp))

        Button(
            onClick = onReturnToMenu,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(text = "Volver al menu")
        }
        Button(
            onClick = {
                val intent = Intent(Intent.ACTION_SEND).apply {
                    type = "text/plain"
                    putExtra(Intent.EXTRA_TEXT,"He conseguido $score punts")
                }
                context.startActivity(Intent.createChooser(intent,"compartir resultado"))
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(text = "Compartir")
    }

    }
}