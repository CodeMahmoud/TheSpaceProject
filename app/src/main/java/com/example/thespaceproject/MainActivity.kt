package com.example.thespaceproject

import android.os.Bundle
import android.widget.Space
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import coil.compose.AsyncImage
import com.example.thespaceproject.model.FlightResult
import com.example.thespaceproject.ui.theme.TheSpaceProjectTheme
import com.example.thespaceproject.viewmodel.FlightViewModel
import dagger.hilt.android.AndroidEntryPoint
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlin.compareTo
import kotlin.toString

import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import com.example.thespaceproject.mvi.FlightContract
import kotlinx.coroutines.flow.receiveAsFlow



@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    @OptIn(ExperimentalMaterial3Api::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TheSpaceProjectTheme {
                val navController = rememberNavController()
                Scaffold(
                    modifier = Modifier.fillMaxSize(),
                    topBar = {
                        TopAppBar(title = {
                            Text("Space flights Articles", fontWeight = FontWeight(800))
                        })
                    }
                ) { innerPadding ->
                    val viewModel: FlightViewModel = hiltViewModel()

                    LaunchedEffect(Unit) {
                        viewModel.effects.collect { effect ->
                            when (effect) {
                                is FlightContract.Effect.NavigateToDetail ->
                                    navController.navigate(
                                        "FlightsDetailsScreen/${effect.flightId}"
                                    )
                                is FlightContract.Effect.NavigateBack ->
                                    navController.popBackStack()
                                is FlightContract.Effect.ShowError ->
                                {  }
                            }
                        }
                    }

                    NavHost(
                        navController = navController,
                        startDestination = "FlightScreen"
                    ) {
                        composable("FlightScreen") {
                            FlightScreen(
                                viewModel = viewModel,
                                modifier = Modifier.padding(innerPadding)
                            )
                        }
                        composable("FlightsDetailsScreen/{flightId}") { backStack ->
                            val flightId = backStack.arguments
                                ?.getString("flightId")?.toIntOrNull()
                            FlightsDetailsScreen(
                                viewModel = viewModel,
                                flightId = flightId
                            )
                        }
                    }
                }
            }
        }
    }
}



@Composable
fun FlightScreen(
    viewModel: FlightViewModel,
    modifier: Modifier = Modifier
) {
    val state by viewModel.state.collectAsState()

    LaunchedEffect(Unit) {
        viewModel.handleIntent(FlightContract.Intent.LoadFlights)
    }

    Box(
        modifier = modifier.fillMaxSize().padding(top = 100.dp),
        contentAlignment = Alignment.Center
    ) {
        when {
            state.isLoading -> CircularProgressIndicator()
            state.error != null -> Text("Error: ${state.error}")
            else -> {
                LazyColumn(
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    items(state.flights) { flight ->
                        FlightItems(
                            flight = flight,
                            onClick = {
                                viewModel.handleIntent(
                                    FlightContract.Intent.FlightClicked(flight.id)
                                )
                            }
                        )
                    }
                }
            }
        }
    }
}



@Composable
fun FlightItems(
    flight: FlightResult,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth().clickable { onClick() }
    ) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            AsyncImage(
                model = flight.image_url,
                contentDescription = flight.summary,
                modifier = Modifier.size(100.dp)
            )
            Column(modifier = Modifier.padding(start = 10.dp)) {
                Text("Space flight number: ${flight.id}", fontWeight = FontWeight.SemiBold)
                Text(flight.title, fontWeight = FontWeight.Bold)
            }
        }
    }
}


@Composable
fun FlightsDetailsScreen(
    viewModel: FlightViewModel,
    flightId: Int?
) {
    val state by viewModel.state.collectAsState()
    val flight = state.flights.firstOrNull { it.id == flightId }

    Box(
        modifier = Modifier.fillMaxSize().padding(top = 100.dp),
        contentAlignment = Alignment.Center
    ) {
        when {
            state.isLoading -> CircularProgressIndicator()
            flight == null  -> Text("Flight not found")
            else -> {
                LazyColumn(contentPadding = PaddingValues(16.dp)) {
                    item {
                        Text("Flight: ${flight.id}", fontSize = 40.sp, fontWeight = FontWeight.Bold)
                        Text(flight.title, fontSize = 24.sp, fontWeight = FontWeight.SemiBold)
                        AsyncImage(model = flight.image_url,
                            contentDescription = flight.summary,
                            modifier = Modifier.size(300.dp))
                        Text(flight.summary, fontSize = 24.sp)
                        Text("Published on: ${flight.published_at.substring(0, 10)}")

                        Button(onClick = {
                            viewModel.handleIntent(FlightContract.Intent.BackClicked)
                        }) {
                            Text("< Back")
                        }
                    }
                }
            }
        }
    }
}






