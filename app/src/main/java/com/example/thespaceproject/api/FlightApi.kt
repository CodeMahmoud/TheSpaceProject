package com.example.spaceflightsapp.api
//import com.example.thespaceproject.model.FlightResult
import com.example.thespaceproject.model.FlightResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface FlightApi {
    @GET("articles/")


    suspend fun searchFlights(@Query("format") format : String = "json"): FlightResponse
}