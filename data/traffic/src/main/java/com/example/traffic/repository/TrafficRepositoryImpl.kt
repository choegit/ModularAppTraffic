package com.example.traffic.repository

import com.example.traffic.datasource.TrafficDataSource
import com.example.traffic.model.AppTraffic
import javax.inject.Inject

class TrafficRepositoryImpl @Inject constructor(
    private val dataSource: TrafficDataSource
) : TrafficRepository {
    override suspend fun getAppTrafficList(): List<AppTraffic> {
        return dataSource.loadAppTraffic()
    }
}