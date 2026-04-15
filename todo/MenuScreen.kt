package com.example.myapplication.ui.menu

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myapplication.R

@Composable
fun MenuScreen(onNavigateToGame: (String,String,Int) -> Unit){
    var menuAbierto by remember { mutableStateOf(false) }
    var seleccionarDificultad by remember { mutableStateOf("Facil") }
    var menuAbiertoCategoria by remember { mutableStateOf(false) }
    var seleccionarCategoria by remember { mutableStateOf("todas") }
    val categoria = listOf("todas", "Geografia", "Ciència", "Matemàtiques", "Art", "Literatura", "Història", "Natura")
    val dificultad = listOf("Todos", "Facil", "Intermedio", "Dificil")
    var partidaId by rememberSaveable { mutableStateOf(0) }
    Column(
        modifier = Modifier.fillMaxSize().padding(32.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Trivial",
            fontSize = 36.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(16.dp))
        Image(
            painter = painterResource(id = R.drawable.logo_app),
            contentDescription = "Logo",
            modifier = Modifier.size(120.dp),
        )
        Spacer(modifier = Modifier.height(40.dp))

        Text(text = "Dificultad:", fontSize = 18.sp)

        Spacer(modifier = Modifier.height(10.dp))

        Box{
            OutlinedButton(onClick = { menuAbierto = true }){
                Text(text = seleccionarDificultad)
            }
            DropdownMenu(
                expanded = menuAbierto,
                onDismissRequest = { menuAbierto = false }
            ){
                dificultad.forEach { opcion ->
                    DropdownMenuItem(
                        text = { Text(text = opcion) },
                        onClick = {
                            seleccionarDificultad = opcion
                            menuAbierto = false
                        }
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))
        Text(text = "Categoria:", fontSize = 18.sp)
        Spacer(modifier = Modifier.height(10.dp))

        Box{
            OutlinedButton(onClick = { menuAbiertoCategoria = true }){
                Text(text = seleccionarCategoria)
            }
            DropdownMenu(
                expanded = menuAbiertoCategoria,
                onDismissRequest = { menuAbiertoCategoria = false }
            ){
                categoria.forEach { opcion ->
                    DropdownMenuItem(
                        text = { Text(text = opcion) },
                        onClick = {
                            seleccionarCategoria = opcion
                            menuAbiertoCategoria = false
                        }
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(40.dp))

        Button(
            onClick = {
                partidaId++
                onNavigateToGame(seleccionarDificultad,seleccionarCategoria,partidaId) },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(text = "Partida nueva")
        }
    }
}