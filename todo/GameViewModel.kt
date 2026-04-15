package com.example.myapplication.ui.game

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myapplication.data.Data
import com.example.myapplication.domain.QuestionProvider
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class GameViewModel(dificultad: String,categoria: String) : ViewModel() {
    private val _preguntas = MutableStateFlow<List<Data>>(emptyList())
    private val _rondaActual = MutableStateFlow(0)
    val rondaActual: StateFlow<Int> = _rondaActual.asStateFlow()
    private val _puntuacion = MutableStateFlow(0)
    val puntuacion: StateFlow<Int> = _puntuacion.asStateFlow()
    private val _tiempoRestante = MutableStateFlow(10)
    val tiempoRestante: StateFlow<Int> = _tiempoRestante.asStateFlow()
    private val _juegoTerminado = MutableStateFlow(false)
    val juegoTerminado: StateFlow<Boolean> = _juegoTerminado.asStateFlow()
    private val _preguntaActual = MutableStateFlow<Data?>(null)
    val preguntaActual: StateFlow<Data?> = _preguntaActual.asStateFlow()
    private val _respuestasMezcladas = MutableStateFlow<List<String>>(emptyList())
    val respuestasMezcladas: StateFlow<List<String>> = _respuestasMezcladas.asStateFlow()
    private val _totalPreguntas = MutableStateFlow(0)
    val totalPreguntas: StateFlow<Int> = _totalPreguntas.asStateFlow()

    private var temporizador: Job? = null

    init {
        iniciarJuego(dificultad, categoria)
    }

    private fun iniciarJuego(dificultad: String,categoria: String) {
        _preguntas.value = QuestionProvider.getPreguntasByDificultad(dificultad, categoria).shuffled().take(10)
        _totalPreguntas.value = _preguntas.value.size
        _rondaActual.value = 0
        _puntuacion.value = 0
        _juegoTerminado.value = false
        cargarPregunta()
    }

    private fun cargarPregunta() {
        val pregunta = _preguntas.value.getOrNull(_rondaActual.value)
        _preguntaActual.value = pregunta
        _respuestasMezcladas.value = pregunta?.respuesta?.shuffled() ?: emptyList()
        iniciarTemporizador()
    }

    private fun iniciarTemporizador() {
        temporizador?.cancel()
        temporizador = viewModelScope.launch {
            _tiempoRestante.value = 10
            while (_tiempoRestante.value > 0) {
                delay(1000)
                _tiempoRestante.value--
            }
            siguientePregunta()
        }
    }

    fun responder(respuesta: String) {
        temporizador?.cancel()
        if (respuesta == _preguntaActual.value?.acierto) {
            _puntuacion.value++
        }
        siguientePregunta()
    }

    private fun siguientePregunta() {
        if (_rondaActual.value < _preguntas.value.size - 1) {
            _rondaActual.value++
            cargarPregunta()
        } else {
            _juegoTerminado.value = true
        }
    }
}