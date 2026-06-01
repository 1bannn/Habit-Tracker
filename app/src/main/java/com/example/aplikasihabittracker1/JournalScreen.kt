package com.example.aplikasihabittracker1

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.compose.foundation.border
import androidx.compose.runtime.LaunchedEffect
import com.example.aplikasihabittracker1.database.NoteEntity


@Composable
fun JournalScreen(navController: NavController, viewModel: AppViewModel) {

    LaunchedEffect(Unit) { viewModel.loadNotes() }

    val backgroundBrush = when (ThemeState.selectedTheme) {
        "Pita"    -> Brush.linearGradient(listOf(Color(0xFFFFF0F0), Color(0xFFFFF0F0)))
        "Bintang" -> Brush.linearGradient(listOf(Color(0xFF9AA0AD), Color(0xFF9AA0AD)))
        else      -> Brush.linearGradient(listOf(Color.White, Color.White))
    }

    val titleColor = when (ThemeState.selectedTheme) {
        "Bintang" -> Color.White
        else      -> Color.Black
    }

    val fabColor = when (ThemeState.selectedTheme) {
        "Pita"    -> Color(0xFFE8A0A0)
        "Bintang" -> Color(0xFF2952A3)
        else      -> Color(0xFFAAAAAA)
    }

    val cardColor = when (ThemeState.selectedTheme) {
        "Pita"    -> Color.White.copy(alpha = 0.75f)
        "Bintang" -> Color.White.copy(alpha = 0.20f)
        else      -> Color.White
    }

    val cardTextColor = when (ThemeState.selectedTheme) {
        "Bintang" -> Color.White
        else      -> Color.Black
    }

    Scaffold(
        containerColor = Color.Transparent,
        bottomBar = { BottomNavBar(navController) },
        floatingActionButton = {
            FloatingActionButton(
                onClick = { navController.navigate("addnote") },
                containerColor = fabColor,
                shape = CircleShape,
                modifier = Modifier.size(56.dp)
            ) {
                Icon(Icons.Default.Add, contentDescription = "Add Note",
                    tint = Color.White)
            }
        },
        floatingActionButtonPosition = FabPosition.End
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(brush = backgroundBrush)
        ) {
            // Pattern overlay
            PatternOverlay(theme = ThemeState.selectedTheme)

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
                    .padding(horizontal = 24.dp)
            ) {
                Spacer(Modifier.height(24.dp))

                Text(
                    text = "Notes",
                    fontSize = 26.sp,
                    fontWeight = FontWeight.Bold,
                    color = titleColor
                )

                Spacer(Modifier.height(16.dp))

                if (viewModel.notes.isEmpty()) {
                    // Empty state
                    Box(
                        contentAlignment = Alignment.Center,
                        modifier = Modifier.fillMaxSize()
                    ) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text("📔", fontSize = 80.sp)
                            Spacer(Modifier.height(16.dp))
                            Text(
                                text = "add your notes",
                                fontSize = 16.sp,
                                color = titleColor.copy(alpha = 0.5f)
                            )
                        }
                    }
                } else {
                    // Notes list
                    LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                        items(viewModel.notes, key = { it.id }) { note ->
                            NoteCard(
                                note = note,
                                cardColor = cardColor,
                                textColor = cardTextColor,
                                onDelete = { viewModel.deleteNote(note) }
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun NoteCard(
    note: NoteEntity,
    cardColor: Color,
    textColor: Color,
    onDelete: () -> Unit
) {
    Card(
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = cardColor),
        modifier = Modifier
            .fillMaxWidth()
            .border(
                width = 1.dp,
                color = Color(0xFFE0E0E0),
                shape = RoundedCornerShape(16.dp)
            )
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(16.dp)
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = note.title,
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp,
                    color = textColor
                )
                if (note.description.isNotBlank()) {
                    Spacer(Modifier.height(4.dp))
                    Text(
                        text = note.description,
                        fontSize = 13.sp,
                        color = textColor.copy(alpha = 0.6f)
                    )
                }
            }
            IconButton(onClick = onDelete) {
                Icon(
                    Icons.Default.Delete,
                    contentDescription = "Delete",
                    tint = textColor.copy(alpha = 0.5f)
                )
            }
        }
    }
}