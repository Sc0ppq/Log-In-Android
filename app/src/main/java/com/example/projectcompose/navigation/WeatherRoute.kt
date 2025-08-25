package com.example.projectcompose.navigation

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.projectcompose.activities.WeatherScreen
import com.example.projectcompose.activities.WeatherViewModel

// "route wrapper"
@Composable
fun WeatherRoute(
    vm: WeatherViewModel = viewModel()
) {
    val state = vm.state

    when {
        state.loading -> Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            CircularProgressIndicator()
        }
        state.error != null -> Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text("Error: ${state.error}")
                Spacer(Modifier.height(12.dp))
                Button(onClick = { vm.refresh() }) { Text("Refresh") }
            }
        }
        else -> WeatherScreen(
            city = state.city,
            currentTempC = state.currentTempC,
            days = state.days,
            error = state.error,
            notice = state.notice,
            onRefresh = { vm.refresh() }
        )
    }
}
