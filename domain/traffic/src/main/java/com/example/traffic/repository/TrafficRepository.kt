package com.example.traffic.repository

import com.example.traffic.model.AppTraffic

interface TrafficRepository {
    suspend fun getAppTrafficList() : List<AppTraffic>
}