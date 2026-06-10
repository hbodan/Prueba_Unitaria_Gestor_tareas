package com.example.gestordetareas

import androidx.compose.runtime.mutableStateListOf

class GestorTareas {
    // Permite a Compose detectar adiciones y eliminaciones automáticamente
    private val _tareas = mutableStateListOf<Tarea>()
    val tareas: List<Tarea> get() = _tareas

    fun agregarTarea(tarea: Tarea) {
        _tareas.add(tarea)
    }

    fun eliminarTarea(id: String) {
        _tareas.removeAll { it.id == id }
    }

    fun marcarComoCompletada(id: String) {
        val tarea = _tareas.find { it.id == id }
        tarea?.completada = true
    }

    fun obtenerPendientes(): List<Tarea> = _tareas.filter { !it.completada }

    fun contarPendientes(): Int = obtenerPendientes().size

    fun obtenerCompletadas(): List<Tarea> = _tareas.filter { it.completada }

    fun ordenarAlfabeticamente() {
        // En mutableStateListOf, la ordenación requiere reasignar o usar sortBy condicionalmente
        _tareas.sortBy { it.titulo }
    }

    fun calcularPorcentajeCompletadas(): Double {
        if (_tareas.isEmpty()) return 0.0
        return (obtenerCompletadas().size.toDouble() / _tareas.size) * 100
    }
}