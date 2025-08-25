package com.example.projectcompose.activities

import android.annotation.SuppressLint
import android.content.res.Configuration
import androidx.annotation.DrawableRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.projectcompose.R
import com.example.projectcompose.ui.theme.ProjectComposeTheme
import java.time.LocalDate
import java.time.format.TextStyle
import java.util.Locale

@Composable
fun WeatherScreen(
    city: String,
    currentTempC: Int?,
    days: List<DailyUI>,
    error: String? = null,
    notice: String? = null,// informative banner
    onRefresh: () -> Unit = {} // refresh button callback
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.radialGradient(
                    colors = listOf(Color(0xFF75758F), Color(0xFF4C4D62)),
                    radius = 800f
                )
            ),
        contentAlignment = Alignment.Center
    ) {
        Column(Modifier.fillMaxWidth(), horizontalAlignment = Alignment.CenterHorizontally) {

            // notice for internet connection
            if (notice != null) {
                Surface(
                    color = MaterialTheme.colorScheme.secondaryContainer,
                    contentColor = MaterialTheme.colorScheme.onSecondaryContainer,
                    shape = MaterialTheme.shapes.medium,
                    tonalElevation = 2.dp,
                    modifier = Modifier
                        .padding(horizontal = 24.dp, vertical = 8.dp)
                        .fillMaxWidth()
                ) {
                    Text(
                        text = notice,
                        style = MaterialTheme.typography.labelMedium,
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp)
                    )
                }
            }

            WeatherCard(
                city = city,
                currentTempC = currentTempC,
                days = days,
                modifier = Modifier
                    .padding(24.dp)
                    .fillMaxWidth()
                    .wrapContentHeight()
            )

            // refresh button
            Button(
                onClick = onRefresh,
                modifier = Modifier
                    .padding(horizontal = 24.dp)
                    .fillMaxWidth()
            ) {
                Text("Refresh")
            }

            if (error != null) {
                Spacer(Modifier.height(8.dp))
                Text(
                    text = error,
                    color = Color.Yellow,
                    style = MaterialTheme.typography.labelMedium
                )
            }
        }
    }
}

@Composable
private fun WeatherCard(
    city: String,
    currentTempC: Int?,
    days: List<DailyUI>,
    modifier: Modifier = Modifier
) {
    val scheme = MaterialTheme.colorScheme
    Card(
        modifier = modifier,
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.background
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 10.dp),
        shape = MaterialTheme.shapes.extraLarge
    ) {
        Column(Modifier.fillMaxWidth()) {
            // Top: city + big icon + current temp
            Row(
                Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(Modifier.weight(1f)) {
                    Text(
                        text = "CURRENTLY",
                        color = MaterialTheme.colorScheme.onBackground,
                        style = MaterialTheme.typography.labelSmall,
                        letterSpacing = 1.2.sp
                    )
                    Text(
                        text = city.uppercase(Locale.getDefault()),
                        color = MaterialTheme.colorScheme.onBackground,
                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.SemiBold)
                    )
                    Spacer(Modifier.height(12.dp))
                    WeatherIcon(
                        code = days.firstOrNull()?.weatherCode ?: 0,
                        size = 50,
                    )
                }

                Box(
                    Modifier
                        .padding(horizontal = 16.dp)
                        .width(1.dp)
                        .height(56.dp)
                        .background(scheme.onSurface.copy(alpha = 0.12f))
                )

                Column(horizontalAlignment = Alignment.End) {
                    Text(
                        text = (currentTempC ?: days.firstOrNull()?.maxC ?: 0).toString(),
                        color = MaterialTheme.colorScheme.onBackground,
                        fontSize = 56.sp,
                        fontWeight = FontWeight.Light,
                        lineHeight = 56.sp
                    )
                    Text(
                        text = "°C",
                        color = MaterialTheme.colorScheme.onBackground,
                        style = MaterialTheme.typography.bodySmall
                    )
                }
            }

            Box(
                Modifier
                    .fillMaxWidth()
                    .height(1.dp)
                    .background(scheme.onSurface.copy(alpha = 0.08f))
            )

            ForecastStrip(days = days)
        }
    }
}

@Composable
private fun ForecastItem(day: DailyUI, isToday: Boolean) {
    val labelColor =
        if (isToday) MaterialTheme.colorScheme.secondary else MaterialTheme.colorScheme.primary

    Column(
        modifier = Modifier
            .padding(vertical = 6.dp, horizontal = 4.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = day.dayOfWeek.uppercase(Locale.getDefault()),
            style = MaterialTheme.typography.labelSmall,
            color = labelColor,
            maxLines = 1,
            overflow = TextOverflow.Clip
        )

        Spacer(Modifier.height(6.dp))

        WeatherIcon(code = day.weatherCode, size = 35)

        Spacer(Modifier.height(6.dp))

        Text(
            "${day.maxC}°",
            style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.SemiBold),
            color = MaterialTheme.colorScheme.onBackground
        )
        Text(
            "${day.minC}°",
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.7f)
        )
    }
}

@Composable
private fun ForecastStrip(days: List<DailyUI>) {
    val scheme = MaterialTheme.colorScheme
    Column(Modifier.fillMaxWidth()) {
        LazyRow(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 12.dp, vertical = 8.dp),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            itemsIndexed(days) { index, day ->
                ForecastItem(
                    day = day,
                    isToday = index == 0
                )
            }
        }

        Spacer(
            Modifier
                .fillMaxWidth()
                .height(6.dp)
                .clip(MaterialTheme.shapes.small)
                .background(scheme.onSurface.copy(alpha = 0.06f))
        )
    }
}

@SuppressLint("SupportAnnotationUsage")
@Composable
private fun WeatherIcon(code: Int, size: Int) {
    @DrawableRes val iconRes = remember(code) {
        when (code) {
            0 -> R.drawable.ic_sunny         // clear
            1, 2, 3 -> R.drawable.ic_overcast         // partly/overcast
            45, 48 -> R.drawable.ic_fog    // fog
            51, 53, 55, 56, 57 -> R.drawable.ic_drizzle   // light/moderate/ dense drizzle ,  light/moderate freezing drizzle
            61, 63, 65 -> R.drawable.ic_rain  // light/moderate/heavy rain
            66, 67 -> R.drawable.ic_freezing_rain      // light/moderate freezing rain
            71, 73, 75 -> R.drawable.ic_snow  // light/moderate/heavy snow
            77 -> R.drawable.ic_grain          // snow grains
            80, 81, 82 -> R.drawable.ic_shower  // light/moderate/heavy showers
            85, 86 -> R.drawable.ic_snow_shower     // light/moderate snow showers
            95, 96, 99 -> R.drawable.ic_thunderstorm // thunderstorm
            else -> R.drawable.ic_sunny
        }
    }
    Image(
        painter = painterResource(id = iconRes),
        contentDescription = null,
        modifier = Modifier.size(size.dp),
        colorFilter = ColorFilter.tint(MaterialTheme.colorScheme.onBackground)
    )
}

data class DailyUI(
    val date: LocalDate,
    val weatherCode: Int,
    val maxC: Int,
    val minC: Int
) {
    val dayOfWeek: String =
        date.dayOfWeek.getDisplayName(TextStyle.SHORT, Locale.getDefault())
}

@Preview(
    name = "Weather – Light",
    uiMode = Configuration.UI_MODE_NIGHT_NO,
    showBackground = true
)
@Composable
private fun WeatherPreviewLight() {
    ProjectComposeTheme(darkTheme = false, dynamicColor = false) {
        WeatherScreen(
            city = "NEW YORK CITY",
            currentTempC = 8,
            days = previewData()
        )
    }
}

@Preview(
    name = "Weather – Dark",
    uiMode = Configuration.UI_MODE_NIGHT_YES,
    showBackground = true
)
@Composable
private fun WeatherPreviewDark() {
    ProjectComposeTheme(darkTheme = true, dynamicColor = false) {
        WeatherScreen(
            city = "NEW YORK CITY",
            currentTempC = 8,
            days = previewData()
        )
    }
}

// fake data for preview
private fun previewData(): List<DailyUI> {
    val start = LocalDate.now()
    val codes = listOf(80, 3, 3, 80, 3, 3, 3)
    val max = listOf(24, 27, 29, 26, 21, 19, 21)
    val min = listOf(16, 15, 13, 15, 14, 10, 9)
    return List(7) { i ->
        DailyUI(
            date = start.plusDays(i.toLong()),
            weatherCode = codes[i],
            maxC = max[i],
            minC = min[i]
        )
    }
}
