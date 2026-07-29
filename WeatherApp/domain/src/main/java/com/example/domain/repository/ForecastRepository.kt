package com.example.domain.repository

import com.example.domain.model.Location

interface ForecastRepository {
    suspend fun getForecast(latitude: Double, longitude: Double): Location
}