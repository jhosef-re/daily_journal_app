package com.jh.daily_journal.ui.screens

import android.util.Log
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.jh.daily_journal.data.model.Entry
import com.jh.daily_journal.ui.MainViewModel
import java.time.LocalDate
import java.time.format.DateTimeFormatter

@Composable
fun AllEntriesScreen(
    viewModel: MainViewModel = viewModel(),
    onEditEntry: (Entry) -> Unit = {}
) {
    // Cambia getAllEntriesActivate() por el método correcto
    val entries = viewModel.getAllEntriesActivate().collectAsState(initial = emptyList())

    // Debug mejorado
    LaunchedEffect(entries.value) {
        println("📋 Total de entradas: ${entries.value.size}")
        entries.value.forEach { entry ->
            println("📝 ID: ${entry.id} | Fecha: ${entry.date} | Mood: ${entry.mood} | Status: ${entry.status}")
        }
    }

    Box(modifier = Modifier.fillMaxSize()) {
        if (entries.value.isEmpty()) {
            // Mensaje cuando no hay entradas
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Text(
                    text = "📝",
                    fontSize = 48.sp
                )
                Spacer(modifier = Modifier.height(16.dp))
                Text(
                    text = "No hay entradas todavía",
                    style = MaterialTheme.typography.headlineSmall,
                    color = Color.Gray
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "Comienza a registrar tu día",
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color.Gray
                )
            }
        } else {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(entries.value, key = { it.id }) { entry ->
                    EntryCard(
                        entry = entry,
                        viewModel = viewModel,
                        onEdit = { onEditEntry(entry) }
                    )
                }
            }
        }
    }
}

@Composable
fun EntryCard(
    entry: Entry,
    viewModel: MainViewModel,
    onEdit: () -> Unit = {}
) {
    val today = LocalDate.now()
    val yesterday = today.minusDays(1)

    // Manejo seguro del parseo de fecha
    val entryDate = try {
        LocalDate.parse(entry.date)
    } catch (e: Exception) {
        println("⚠️ Error parseando fecha: ${entry.date}")
        LocalDate.now()
    }

    val displayDate = when (entryDate) {
        today -> "Hoy"
        yesterday -> "Ayer"
        else -> entryDate.format(DateTimeFormatter.ofPattern("dd/MM/yyyy"))
    }

    // Map mood a color y emoji
    val moodMap = mapOf(
        "Genial" to Pair(Color(0xFF03A9F4), "😄"),
        "Bueno" to Pair(Color(0xFF4CAF50), "🙂"),
        "Meh" to Pair(Color(0xFFFFF176), "😐"),
        "Mal" to Pair(Color(0xFFFFA726), "😕"),
        "Terrible" to Pair(Color(0xFFE57373), "😭")
    )
    val (color, emoji) = moodMap[entry.mood] ?: Pair(Color.Gray, "❓")

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFFF5F5F5)),
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        modifier = Modifier
                            .size(40.dp)
                            .background(color, shape = MaterialTheme.shapes.medium),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(text = emoji, fontSize = 20.sp)
                    }

                    Spacer(modifier = Modifier.width(12.dp))

                    Column {
                        Text(
                            text = displayDate,
                            style = MaterialTheme.typography.titleMedium,
                            fontSize = 16.sp
                        )
                        Text(
                            text = entry.mood,
                            style = MaterialTheme.typography.bodySmall,
                            color = Color.Gray,
                            fontSize = 12.sp
                        )
                    }
                }

                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Button(
                        onClick = {
                            Log.d("EntryCard_DEBUG", "🖱️ Botón EDITAR presionado - Entry ID: ${entry.id}, Fecha: $entryDate, Hoy: $today")
                            onEdit()
                        },
                        enabled = entryDate == today,
                        contentPadding = PaddingValues(horizontal = 12.dp, vertical = 4.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = MaterialTheme.colorScheme.primary,
                            disabledContainerColor = Color.Gray.copy(alpha = 0.3f)
                        )
                    ) {
                        Text("Editar", fontSize = 14.sp)
                    }

                    Button(
                        onClick = {
                            Log.d("EntryCard_DEBUG", "🖱️ Botón ARCHIVAR presionado - Entry ID: ${entry.id}, Status actual: ${entry.status}")
                            viewModel.updateStatus(
                                entryId = entry.id,
                                newStatus = true  // ✅ true = archivar (ocultar)
                            )
                        },
                        contentPadding = PaddingValues(horizontal = 12.dp, vertical = 4.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color(0xFFFF9800)
                        )
                    ) {
                        Text("Archivar", fontSize = 14.sp)
                    }
                }
            }

            if (entry.note.isNotBlank()) {
                Spacer(modifier = Modifier.height(12.dp))
                Text(
                    text = entry.note,
                    style = MaterialTheme.typography.bodyMedium,
                    fontSize = 14.sp,
                    color = Color.DarkGray
                )
            }
        }
    }
}