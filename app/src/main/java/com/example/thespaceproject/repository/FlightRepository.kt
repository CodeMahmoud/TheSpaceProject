package com.example.thespaceproject.repository

import com.example.spaceflightsapp.api.FlightApi
import com.example.thespaceproject.model.FlightResult
import com.example.thespaceproject.remote.RetrofitClient.api
import jakarta.inject.Inject
import jakarta.inject.Singleton
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

@Singleton
class FlightRepository @Inject constructor(private val api: FlightApi){
    suspend fun getFlights(): Result<List<FlightResult>> = withContext(Dispatchers.IO) {
        try {
            val response = api.searchFlights("json")
            val flights = response.results
            Result.success(flights)
        } catch (e: Exception){
            Result.failure(e)
        }
    }
}