package com.example.thespaceproject.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.thespaceproject.mvi.FlightContract
import com.example.thespaceproject.repository.FlightRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject


@HiltViewModel
class FlightViewModel @Inject constructor(
    private val flightRepository: FlightRepository
) : ViewModel() {

    private val _state = MutableStateFlow(FlightContract.State())
    val state: StateFlow<FlightContract.State> = _state.asStateFlow()

    private val _effects = Channel<FlightContract.Effect>(Channel.BUFFERED)
    val effects = _effects.receiveAsFlow()

    fun handleIntent(intent: FlightContract.Intent) {
        when (intent) {
            is FlightContract.Intent.LoadFlights   -> loadFlights()
            is FlightContract.Intent.FlightClicked -> onFlightClicked(intent.flightId)
            is FlightContract.Intent.BackClicked   -> onBackClicked()
        }
    }

    private fun loadFlights() {
        viewModelScope.launch {
            _state.update { it.copy(isLoading = true, error = null) }

            flightRepository.getFlights()
                .onSuccess { flights ->
                    _state.update {
                        it.copy(isLoading = false, flights = flights)
                    }
                }
                .onFailure { error ->
                    _state.update { it.copy(isLoading = false) }
                    _effects.send(
                        FlightContract.Effect.ShowError(
                            error.message ?: "Unknown error"
                        )
                    )
                }
        }
    }

    private fun onFlightClicked(flightId: Int) {
        viewModelScope.launch {
            _state.update { it.copy(selectedFlightId = flightId) }
            _effects.send(FlightContract.Effect.NavigateToDetail(flightId))
        }
    }

    private fun onBackClicked() {
        viewModelScope.launch {
            _state.update { it.copy(selectedFlightId = null) }
            _effects.send(FlightContract.Effect.NavigateBack)
        }
    }
}
