package com.example.domain.model

data class Location(
    val latitude: Double,
    val longitude: Double,
    val timeZone: String,
    val timeZoneAbbreviation: String,
    val elevation: Float,
    val current: Weather
)
