package com.example.thespaceproject.domain.model

data class Flight(
    val id: Int,
    val title: String,
    val summary: String,
    val imageUrl: String,
    val publishedAt: String,
    val newsSite: String
)
