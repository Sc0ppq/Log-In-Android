package com.example.projectcompose.activities

import android.Manifest
import android.annotation.SuppressLint
import android.app.Application
import android.content.Context
import android.net.ConnectivityManager
import android.net.NetworkCapabilities
import androidx.annotation.RequiresPermission
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.projectcompose.data.ForecastResponse
import com.example.projectcompose.data.NetworkClient
import com.example.projectcompose.database.AppDatabase
import com.example.projectcompose.database.WeatherCache
import kotlinx.coroutines.flow.firstOrNull
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.launch
import kotlinx.serialization.json.Json
import java.time.LocalDate
import kotlin.math.roundToInt

data class WeatherState(
    val city: String = "CLUJ-NAPOCA",
    val currentTempC: Int? = null,
    val days: List<DailyUI> = emptyList(),
    val loading: Boolean = false, // for spinner
    val error: String? = null, // no cache / no internet
    val notice: String? = null // offline info banner
)

// logic and state for WeatherScreen
class WeatherViewModel(app: Application) : AndroidViewModel(app) {

    // observable state for the UI
    var state by mutableStateOf(WeatherState())
        private set

    private val api = NetworkClient.api
    private val dao = AppDatabase.get(app).weatherDao()

    // serializer compatible with NetworkClient
    private val json = Json { ignoreUnknownKeys = true; explicitNulls = false }

    private val ttlMinutes = 30

    init {
        // UI observers cache -> instantly show latest data, if it exists
        viewModelScope.launch {
            dao.observe()
                .map { cache -> cache?.let { toUi(fromJson(it.payload)) } ?: emptyList() }
                .collect { days ->
                    state = state.copy(
                        days = days,
                        currentTempC = days.firstOrNull()?.maxC,
                        // if we have data in db, stop showing the spinner
                        loading = false
                    )
                }
        }

        // tries to refresh at start
        refresh()
    }

    fun refresh(lat: Double = 46.7667, lon: Double = 23.6) {
        viewModelScope.launch {
            state = state.copy(loading = true, error = null)

            val now = System.currentTimeMillis()
            val cached = dao.getOnce()
            val online = isOnline(getApplication())

            if (!online) {
                if (cached != null) {
                    // local data -> show banner, no fetch
                    state = state.copy(
                        loading = false,
                        error = null,
                        notice = "No internet — showing latest saved data"
                    )
                } else {
                    // no data
                    state = state.copy(
                        loading = false,
                        error = "No internet and no cached data",
                        notice = null
                    )
                }
                return@launch
            }

            // we are online here, clear previous offline notice
            state = state.copy(notice = null)


            val isFresh = cached != null && now - cached.updatedAt < ttlMinutes * 60_000

            // if we have cache, no more loading spinner
            state = state.copy(
                loading = cached == null,   // only if nothing is stored locally
                error = null
            )

            if (isFresh) {
                // fresh cache, no need to re-fetch
                state = state.copy(loading = false, notice = null)
                return@launch
            }

            // catches errors
            runCatching {
                api.getDailyForecast(latitude = lat, longitude = lon)
            }.onSuccess { resp ->
                // save json in db
                val payload = json.encodeToString(ForecastResponse.serializer(), resp)
                dao.upsert(WeatherCache(updatedAt = now, payload = payload))

                // update ui
                val days = toUi(resp)
                state = state.copy(
                    loading = false,
                    days = days,
                    currentTempC = days.firstOrNull()?.maxC,
                    error = null,
                    notice = null // success online => clear offline banner
                )
            }.onFailure { err ->
                // fallback from db
                val offline = dao.getOnce()
                if (offline != null) {
                    state = state.copy(
                        loading = false,
                        error = null, // no error for cache
                        notice = "No internet — showing latest saved data" // for banner
                    )
                } else {
                    state = state.copy(
                        loading = false,
                        error = "No internet and no cached data",
                        notice = null
                    )
                }
            }
        }
    }

    // helpers
    private fun fromJson(payload: String): ForecastResponse =
        json.decodeFromString(ForecastResponse.serializer(), payload)

    private fun toUi(resp: ForecastResponse): List<DailyUI> {
        val d = resp.daily ?: return emptyList()
        val n = minOf(d.time.size, d.weatherCode.size, d.tempMax.size, d.tempMin.size)
        return List(n) { i ->
            DailyUI(
                date = LocalDate.parse(d.time[i]),
                weatherCode = d.weatherCode[i],
                maxC = d.tempMax[i].roundToInt(),
                minC = d.tempMin[i].roundToInt()
            )
        }
    }


    private fun isOnline(context: Context): Boolean {
        val cm = context.getSystemService(Context.CONNECTIVITY_SERVICE) as ConnectivityManager
        val network = cm.activeNetwork ?: return false
        val caps = cm.getNetworkCapabilities(network) ?: return false
        // INTERNET + VALIDATED => internet access
        return caps.hasCapability(NetworkCapabilities.NET_CAPABILITY_INTERNET) &&
                caps.hasCapability(NetworkCapabilities.NET_CAPABILITY_VALIDATED)
    }
}
