package com.example.lr3.data

data class Project(
    val id: Int,
    val name: String,
    val description: String,
    val progress: Float // Прогрес від 0.0 (0%) до 1.0 (100%)
)