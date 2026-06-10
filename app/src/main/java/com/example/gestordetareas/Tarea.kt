package com.example.gestordetareas

data class Tarea(
    val id: String,
    val titulo: String,
    val descripcion: String,
    var completada: Boolean = false
)