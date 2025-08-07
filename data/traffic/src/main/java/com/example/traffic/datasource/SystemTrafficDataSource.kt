package com.example.traffic.datasource

import android.app.usage.NetworkStats
import android.app.usage.UsageStatsManager
import android.content.Context
import android.content.pm.PackageManager
import android.net.ConnectivityManager
import android.os.Build
import android.util.Log
import androidx.annotation.RequiresApi
import com.example.traffic.model.AppTraffic
import java.util.concurrent.TimeUnit
import javax.inject.Inject

@RequiresApi(Build.VERSION_CODES.LOLLIPOP)
class SystemTrafficDataSource @Inject constructor(
    private val context: Context
) : TrafficDataSource {

    override suspend fun loadAppTraffic(): List<AppTraffic> {
        val usageStatsManager =
            context.getSystemService(Context.USAGE_STATS_SERVICE) as UsageStatsManager
        val packageManager = context.packageManager

        val endTime = System.currentTimeMillis()
        val startTime = endTime - TimeUnit.DAYS.toMillis(1) // last 24 hours

        val usageStatsList = usageStatsManager.queryUsageStats(
            UsageStatsManager.INTERVAL_DAILY,
            startTime,
            endTime
        )

        if (usageStatsList.isNullOrEmpty()) {
            Log.w("SystemTrafficDataSource", "No usage stats available. Check permission.")
            return emptyList()
        }

        val appTrafficList = mutableListOf<AppTraffic>()

        for (usageStats in usageStatsList) {
            try {
                val appInfo = packageManager.getApplicationInfo(usageStats.packageName, 0)
                val appName = packageManager.getApplicationLabel(appInfo).toString()
                val timeInForeground = usageStats.totalTimeInForeground

                if (timeInForeground > 0) {
                    appTrafficList.add(AppTraffic(appName, timeInForeground))
                }
            } catch (e: PackageManager.NameNotFoundException) {
                // Ignore unknown apps
            }
        }

        return appTrafficList.sortedByDescending { it.dataUsed }
    }
}