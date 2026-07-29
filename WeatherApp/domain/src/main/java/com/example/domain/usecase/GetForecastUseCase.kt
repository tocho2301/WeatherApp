package com.example.domain.usecase

import com.example.domain.model.Location
import com.example.domain.repository.ForecastRepository

class GetForecastUseCase(
    private val forecastRepository: ForecastRepository
) {
    suspend fun invoke(latitude: Double, longitude: Double): Location {
        return forecastRepository.getForecast(latitude, longitude)
    }
}