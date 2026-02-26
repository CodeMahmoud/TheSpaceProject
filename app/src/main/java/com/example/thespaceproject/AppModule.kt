package com.example.thespaceproject

import com.example.spaceflightsapp.api.FlightApi
import com.example.thespaceproject.repository.FlightRepository
import com.example.thespaceproject.viewmodel.FlightViewModel
import org.koin.dsl.module
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import org.koin.core.module.dsl.*

val appModule = module {

    single {
        Retrofit.Builder()
            .baseUrl("https://api.spaceflightnewsapi.net/v4/")
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(FlightApi::class.java)

    }

    single { FlightRepository(get()) }

    viewModel { FlightViewModel(get()) }
}