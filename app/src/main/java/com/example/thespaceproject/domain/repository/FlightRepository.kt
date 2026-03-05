package com.example.thespaceproject.domain.repository

import com.example.thespaceproject.domain.model.Flight

interface FlightRepository {
    suspend fun getFlights(): Result<List<Flight>>
}
