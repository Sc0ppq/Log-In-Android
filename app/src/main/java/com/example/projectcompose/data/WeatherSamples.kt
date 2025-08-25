package com.example.projectcompose.data
import com.example.projectcompose.activities.DailyUI
import java.time.LocalDate

object WeatherSamples {
    fun week(start: LocalDate = LocalDate.now()): List<DailyUI> {
        val codes = listOf(80, 3, 3, 80, 3, 3, 3)
        val max   = listOf(24, 27, 29, 26, 21, 19, 21)
        val min   = listOf(16, 15, 13, 15, 14, 10, 9)
        return List(7) { i ->
            DailyUI(
                date = start.plusDays(i.toLong()),
                weatherCode = codes[i],
                maxC = max[i],
                minC = min[i]
            )
        }
    }
}
