package com.example.weatherapp

import android.app.Activity
import android.content.IntentSender
import android.content.pm.PackageManager
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.IntentSenderRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.core.content.ContextCompat


import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.weatherapp.pages.ConnectivityState
import com.example.weatherapp.pages.WeatherHomeScreen
import com.example.weatherapp.pages.WeatherHomeUiState
import com.example.weatherapp.pages.WeatherHomeViewModel
import com.example.weatherapp.ui.theme.WeatherAppTheme
import com.example.weatherapp.utils.checkAndRequestPermission
import com.example.weatherapp.utils.checkGpsSettings
import com.example.weatherapp.utils.fetchLocationAndWeather
import com.google.android.gms.common.api.ResolvableApiException
import com.google.android.gms.location.FusedLocationProviderClient
import com.google.android.gms.location.LocationRequest
import com.google.android.gms.location.LocationServices
import com.google.android.gms.location.LocationSettingsRequest
import com.google.android.gms.location.Priority
import com.google.android.gms.location.SettingsClient
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val client: FusedLocationProviderClient = LocationServices
            .getFusedLocationProviderClient(this)
        enableEdgeToEdge()
        setContent {
            WeatherApp(client)
        }
    }
}

@Composable
fun WeatherApp(
    client: FusedLocationProviderClient,
    modifier: Modifier = Modifier) {
    val weatherHomeViewModel: WeatherHomeViewModel = viewModel()
    val context = LocalContext.current
    var permissionGranted by remember { mutableStateOf(false) }
    var locationEnabled by remember { mutableStateOf(false) }
    var locationSettingsChecked by remember { mutableStateOf(false) }


    //permission launcher
    val launcher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { granted ->
       permissionGranted = granted
    }

    //gps settings launcher
    val locationSettingsLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.StartIntentSenderForResult()
    ) { result ->
        if (result.resultCode == Activity.RESULT_OK) {
            locationEnabled = true
        }
    }

    LaunchedEffect(Unit) {
        checkAndRequestPermission(
            context = context,
            launcher = launcher,
            onGranted = {permissionGranted = true}
        )
    }
    LaunchedEffect(permissionGranted) {
        if (permissionGranted && !locationSettingsChecked) {
            locationSettingsChecked = true
            checkGpsSettings(
                context = context,
                locationSettingsLauncher = locationSettingsLauncher,
                onSuccess = {locationEnabled = true}
            )
        }
    }
    LaunchedEffect(locationEnabled) {
        if (locationEnabled) {
            fetchLocationAndWeather(client, weatherHomeViewModel)
        }
    }
    val connectivityState by weatherHomeViewModel.connectivityState.collectAsState()
    WeatherAppTheme {
        WeatherHomeScreen(
            connectivityState === ConnectivityState.Available,
            {
                weatherHomeViewModel.uiState = WeatherHomeUiState.Loading
                weatherHomeViewModel.getWeatherData()
            },
            weatherHomeViewModel.uiState)
    }
}

