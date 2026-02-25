package com.example.thespaceproject.viewmodel

import com.example.thespaceproject.model.FlightResult

sealed class FlightState {
    object Loading : FlightState()
    data class Success(val flights:List<FlightResult>) : FlightState()
    data class Error(val message: String) : FlightState()
}