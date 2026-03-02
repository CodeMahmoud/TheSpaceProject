package com.example.thespaceproject.mvi


import com.example.thespaceproject.model.FlightResult

class FlightContract {

    // ── INTENTS: What the user can do ─────────────────────────
    sealed class Intent {
        object LoadFlights : Intent()         // initial load & retry
        data class FlightClicked(
            val flightId: Int
        ) : Intent()                         // user tapped a flight card
        object BackClicked : Intent()        // user pressed Back
    }

    // ── STATE: Everything the UI needs to render ──────────────
    data class State(
        val isLoading: Boolean = true,
        val flights: List<FlightResult> = emptyList(),
        val error: String? = null,
        val selectedFlightId: Int? = null   // null = list screen
    )

    // ── EFFECTS: One-time events (navigation, snackbar, etc) ──
    sealed class Effect {
        data class NavigateToDetail(val flightId: Int) : Effect()
        object NavigateBack : Effect()
        data class ShowError(val message: String) : Effect()
    }
}
