package com.example.thespaceproject.data.mapper

import com.example.thespaceproject.model.FlightResult
import com.example.thespaceproject.domain.model.Flight

fun FlightResult.toDomain(): Flight {
    return Flight(
        id = id,
        title = title,
        summary = summary,
        imageUrl = image_url,
        publishedAt = published_at,
        newsSite = news_site
    )
}
