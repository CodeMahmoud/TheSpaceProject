package com.example.thespaceproject.model

data class FlightResponse(
    val count: Int,
    val next: String,
    val previous: Any,
    val results: List<FlightResult>
)