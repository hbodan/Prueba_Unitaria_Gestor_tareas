package com.example.gestordetareas;
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

class GestorTareasTest {
    private lateinit var gestor: GestorTareas
    @Before
    fun setup() {
        gestor = GestorTareas()
    }
    @Test
    fun verificarAgregarTarea() {
        val tarea = Tarea("1", "Comprar leche", "Ir al supermercado")
        gestor.agregarTarea(tarea)
        assertEquals(1, gestor.tareas.size)
    }
    @Test
    fun verificarEliminarTarea() {
        val tarea = Tarea("1", "Comprar leche", "")
        gestor.agregarTarea(tarea)
        gestor.eliminarTarea("1")
        assertTrue(gestor.tareas.isEmpty())
    }
    @Test
    fun verificarCompletarTarea() {
        val tarea = Tarea("1", "Estudiar Kotlin", "")
        gestor.agregarTarea(tarea)
        gestor.marcarComoCompletada("1")
        assertTrue(gestor.tareas[0].completada)
    }
    @Test
    fun verificarContarTareasPendientes() {
        gestor.agregarTarea(Tarea("1", "Tarea 1", ""))
        gestor.agregarTarea(Tarea("2", "Tarea 2", "", completada = true))
        gestor.agregarTarea(Tarea("3", "Tarea 3", ""))
        assertEquals(2, gestor.contarPendientes())
    }
    @Test
    fun verificarListaVacia() {
        assertEquals(0, gestor.contarPendientes())
        assertTrue(gestor.tareas.isEmpty())
    }

    @Test
    fun pruebaNegativaFalloIntencional() {
        val gestor = GestorTareas()
        gestor.agregarTarea(Tarea("1", "Ir al gimnasio", ""))
        // Se espera que falle porque el tamaño real es 1, no 5
        assertEquals(5, gestor.tareas.size)
    }
}