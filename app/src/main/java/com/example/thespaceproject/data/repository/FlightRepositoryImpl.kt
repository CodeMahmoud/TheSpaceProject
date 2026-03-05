package com.example.thespaceproject.data.repository

import com.example.spaceflightsapp.api.FlightApi
import com.example.thespaceproject.data.mapper.toDomain
import com.example.thespaceproject.domain.model.Flight
import com.example.thespaceproject.domain.repository.FlightRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class FlightRepositoryImpl @Inject constructor(
    private val api: FlightApi
) : FlightRepository {
    override suspend fun getFlights(): Result<List<Flight>> = withContext(Dispatchers.IO) {
        try {
            val response = api.searchFlights("json")
            val flights = response.results.map { it.toDomain() }
            Result.success(flights)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
