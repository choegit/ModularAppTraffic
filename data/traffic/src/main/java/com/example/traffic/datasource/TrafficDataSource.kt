package com.example.traffic.datasource

import com.example.traffic.model.AppTraffic

interface TrafficDataSource {
    suspend fun loadAppTraffic(): List<AppTraffic>
}