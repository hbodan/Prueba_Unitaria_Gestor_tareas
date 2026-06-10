package com.example.gestordetareas

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import java.util.UUID

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PantallaTareas(gestor: GestorTareas = remember { GestorTareas() }) {
    var textoEntrada by remember { mutableStateOf("") }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Gestión de Tareas") },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.primary
                )
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
            ) {
                Text(
                    text = "Pendientes: ${gestor.contarPendientes()}",
                    modifier = Modifier
                        .padding(16.dp)
                        .testTag("contadorPendientes"),
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
            }

            OutlinedTextField(
                value = textoEntrada,
                onValueChange = { textoEntrada = it },
                label = { Text("Nueva tarea") },
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("campoEntrada"),
                singleLine = true
            )

            Button(
                onClick = {
                    if (textoEntrada.isNotBlank()) {
                        gestor.agregarTarea(
                            Tarea(
                                id = UUID.randomUUID().toString(),
                                titulo = textoEntrada,
                                descripcion = ""
                            )
                        )
                        textoEntrada = ""
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp)
                    .testTag("botonAgregar")
            ) {
                Text("Agregar Tarea")
            }

            HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp))

            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .testTag("listaTareas"),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(gestor.tareas, key = { it.id }) { tarea ->
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 16.dp, vertical = 12.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = tarea.titulo,
                                modifier = Modifier
                                    .weight(1f)
                                    .testTag("tarea_${tarea.titulo}"),
                                style = MaterialTheme.typography.bodyLarge
                            )
                            IconButton(
                                onClick = { gestor.eliminarTarea(tarea.id) },
                                modifier = Modifier.testTag("botonEliminar_${tarea.titulo}")
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Delete,
                                    contentDescription = "Eliminar tarea",
                                    tint = MaterialTheme.colorScheme.error
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}