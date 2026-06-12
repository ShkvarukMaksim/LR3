package com.example.lr3.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.lr3.ui.viewmodel.ProjectsViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetailsProjectScreen(
    projectId: Int,
    viewModel: ProjectsViewModel,
    onBack: () -> Unit,
    onDeleted: () -> Unit
) {
    // Спостерігаємо за списком проєктів і знаходимо потрібний за ID
    val projects by viewModel.projects.collectAsState()
    val project = projects.find { it.id == projectId }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Деталі проєкту", color = Color.White, fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Назад", tint = Color.White)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color(0xFF1E88E5))
            )
        }
    ) { paddingValues ->
        project?.let { proj ->
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues)
                    .padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Text(text = proj.name, fontWeight = FontWeight.Bold, fontSize = 24.sp)
                Text(text = proj.description, color = Color.Gray, fontSize = 16.sp)

                Spacer(modifier = Modifier.height(24.dp))

                // Відображення відсотків (переводимо дробове 0.75f у 75%)
                val progressPercent = (proj.progress * 100).toInt()
                Text(text = "Прогрес", color = Color.Gray, fontSize = 14.sp)
                Text(text = "$progressPercent%", fontWeight = FontWeight.Bold, fontSize = 20.sp)

                // Слайдер для зміни прогресу
                Slider(
                    value = proj.progress,
                    onValueChange = { newValue ->
                        viewModel.updateProgress(proj.id, newValue)
                    },
                    modifier = Modifier.fillMaxWidth(),
                    colors = SliderDefaults.colors(
                        thumbColor = Color(0xFF1E88E5),
                        activeTrackColor = Color(0xFF1E88E5)
                    )
                )

                Spacer(modifier = Modifier.height(24.dp))

                Button(
                    onClick = { /* Кнопка за макетом */ },
                    modifier = Modifier.fillMaxWidth(),
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFF5F5F5), contentColor = Color.Black),
                    elevation = ButtonDefaults.buttonElevation(defaultElevation = 2.dp)
                ) {
                    Text("Редагувати")
                }

                Button(
                    onClick = onDeleted,
                    modifier = Modifier.fillMaxWidth(),
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFF5F5F5), contentColor = Color.Red),
                    elevation = ButtonDefaults.buttonElevation(defaultElevation = 2.dp)
                ) {
                    Text("Видалити", fontWeight = FontWeight.Bold)
                }
            }
        } ?: run {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Text("Проєкт не знайдено")
            }
        }
    }
}