package com.example.gestordetareas

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

class GestorTareasFeaturesTestTest {
    private lateinit var gestor: GestorTareas
    @Before
    fun setup() {
        gestor = GestorTareas()
    }
    @Test
    fun verificarFiltroTareasCompletadas() {
        gestor.agregarTarea(Tarea("1", "Tarea A", ""))
        gestor.agregarTarea(Tarea("2", "Tarea B", "", completada = true))
        val completadas = gestor.obtenerCompletadas()
        assertEquals(1, completadas.size)
        assertEquals("Tarea B", completadas[0].titulo)
    }
    @Test
    fun verificarOrdenamientoAlfabetico() {
        gestor.agregarTarea(Tarea("1", "Zanahoria", ""))
        gestor.agregarTarea(Tarea("2", "Manzana", ""))
        gestor.agregarTarea(Tarea("3", "Banana", ""))
        gestor.ordenarAlfabeticamente()
        assertEquals("Banana", gestor.tareas[0].titulo)
        assertEquals("Manzana", gestor.tareas[1].titulo)
        assertEquals("Zanahoria", gestor.tareas[2].titulo)
    }
    @Test
    fun verificarPorcentajeCompletadas() {
        gestor.agregarTarea(Tarea("1", "T1", ""))
        gestor.agregarTarea(Tarea("2", "T2", "", completada = true))
        gestor.agregarTarea(Tarea("3", "T3", ""))
        gestor.agregarTarea(Tarea("4", "T4", "", completada = true))
        // 2 de 4 tareas completadas = 50.0%
        assertEquals(50.0, gestor.calcularPorcentajeCompletadas(), 0.01)
    }
    @Test
    fun verificarPorcentajeListaVacia() {
        assertEquals(0.0, gestor.calcularPorcentajeCompletadas(), 0.01)
    }
}