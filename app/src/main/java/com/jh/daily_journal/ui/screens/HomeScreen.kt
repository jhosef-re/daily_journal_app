package com.jh.daily_journal.ui.screens

import android.util.Log
import androidx.compose.foundation.layout.*
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.jh.daily_journal.ui.MainViewModel
import com.jh.daily_journal.ui.components.BottomTabs

@Composable
fun HomeScreen(viewModel: MainViewModel) {
    var selectedIndex by remember { mutableStateOf(0) }
    var editingEntryId by remember { mutableStateOf<Int?>(null) }

    Log.d("HomeScreen_DEBUG", "🏠 HomeScreen renderizado - editingEntryId: $editingEntryId")

    // Si hay una entrada en edición, mostrar la pantalla de edición
    if (editingEntryId != null) {
        Log.d("HomeScreen_DEBUG", "✏️ Mostrando EditEntryScreen para ID: $editingEntryId")
        EditEntryScreen(
            entryId = editingEntryId!!,
            viewModel = viewModel,
            onBack = {
                Log.d("HomeScreen_DEBUG", "🔙 Volviendo de EditEntryScreen")
                editingEntryId = null
                selectedIndex = 1 // Volver a la lista de entradas
            }
        )
        return
    }

    Scaffold(
        bottomBar = {
            BottomTabs(
                selectedIndex = selectedIndex,
                onTabSelected = {
                    selectedIndex = it
                    Log.d("HomeScreen_DEBUG", "📑 Tab seleccionado: $it")
                }
            )
        }
    ) { innerPadding ->
        Surface(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            color = MaterialTheme.colorScheme.background
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 24.dp, vertical = 16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "Daily Journal",
                    style = MaterialTheme.typography.headlineMedium,
                    color = MaterialTheme.colorScheme.primary,
                    fontSize = 42.sp
                )

                Spacer(modifier = Modifier.height(12.dp))

                Text(
                    text = "Registra tus pensamientos, notas y emociones de cada día.",
                    style = MaterialTheme.typography.bodyLarge,
                    fontSize = 18.sp
                )

                Spacer(modifier = Modifier.height(24.dp))

                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .weight(1f)
                ) {
                    when (selectedIndex) {
                        0 -> {
                            Log.d("HomeScreen_DEBUG", "📍 Mostrando TodayScreen (índice: $selectedIndex)")
                            TodayScreen(viewModel = viewModel)
                        }
                        1 -> {
                            Log.d("HomeScreen_DEBUG", "📍 Mostrando AllEntriesScreen (índice: $selectedIndex)")
                            AllEntriesScreen(
                                viewModel = viewModel,
                                onEditEntry = { entry ->
                                    Log.d("HomeScreen_DEBUG", "🎯 Callback onEditEntry recibido - ID: ${entry.id}")
                                    editingEntryId = entry.id
                                }
                            )
                        }
                        2 -> {
                            Log.d("HomeScreen_DEBUG", "📍 Mostrando pantalla en construcción (índice: $selectedIndex)")
                            Box(
                                modifier = Modifier.fillMaxSize(),
                                contentAlignment = Alignment.Center
                            ) {
                                Text("Pantalla en construcción", fontSize = 18.sp)
                            }
                        }
                        else -> {
                            Log.e("HomeScreen_DEBUG", "❌ Índice desconocido: $selectedIndex")
                            Box(
                                modifier = Modifier.fillMaxSize(),
                                contentAlignment = Alignment.Center
                            ) {
                                Text("Error: Pantalla no encontrada", fontSize = 18.sp)
                            }
                        }
                    }
                }
            }
        }
    }
}