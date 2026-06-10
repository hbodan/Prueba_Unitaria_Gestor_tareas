package com.example.gestordetareas

import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createComposeRule
import org.junit.Rule
import org.junit.Test

class PantallaTareasTest {
    @get:Rule
    val composeTestRule = createComposeRule()
    @Test
    fun verificarFlujoAgregarYEliminarTarea() {
        composeTestRule.setContent {
            PantallaTareas()
        }

        // 1. Campo de entrada acepta texto correctamente
        composeTestRule.onNodeWithTag("campoEntrada").performTextInput("Aprender Compose")
        composeTestRule.onNodeWithTag("campoEntrada").assertTextContains("Aprender Compose")

        // 2. Botón Agregar responde al clic y la tarea aparece en pantalla
        composeTestRule.onNodeWithTag("botonAgregar").performClick()
        composeTestRule.onNodeWithTag("tarea_Aprender Compose").assertIsDisplayed()

        // 3. Mostrar pendientes: La cantidad es correcta
        composeTestRule.onNodeWithTag("contadorPendientes").assertTextEquals("Pendientes: 1")

        // 4. Eliminar tarea: La tarea desaparece de la lista
        composeTestRule.onNodeWithTag("botonEliminar_Aprender Compose").performClick()
        composeTestRule.onNodeWithTag("tarea_Aprender Compose").assertDoesNotExist()

        // Verificación final del contador
        composeTestRule.onNodeWithTag("contadorPendientes").assertTextEquals("Pendientes: 0")
    }
}