package com.example.thespaceproject.domain.usecase

import com.example.thespaceproject.domain.model.Flight
import com.example.thespaceproject.domain.repository.FlightRepository
import javax.inject.Inject

class GetFlightsUseCase @Inject constructor(
    private val repository: FlightRepository
) {
    suspend operator fun invoke(): Result<List<Flight>> {
        return repository.getFlights()
    }
}
