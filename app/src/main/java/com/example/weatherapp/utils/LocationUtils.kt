package com.example.weatherapp.utils

import android.Manifest
import android.app.Activity
import android.content.Context
import android.content.IntentSender
import android.content.pm.PackageManager
import androidx.activity.compose.ManagedActivityResultLauncher
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.ActivityResult
import androidx.activity.result.ActivityResultLauncher
import androidx.activity.result.IntentSenderRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.annotation.RequiresPermission
import androidx.core.content.ContextCompat
import com.example.weatherapp.pages.WeatherHomeViewModel
import com.google.android.gms.common.api.ResolvableApiException
import com.google.android.gms.location.FusedLocationProviderClient
import com.google.android.gms.location.LocationRequest
import com.google.android.gms.location.LocationServices
import com.google.android.gms.location.LocationSettingsRequest
import com.google.android.gms.location.Priority
import com.google.android.gms.location.SettingsClient


@RequiresPermission(allOf = [Manifest.permission.ACCESS_FINE_LOCATION, Manifest.permission.ACCESS_COARSE_LOCATION])
fun fetchLocationAndWeather(
    client: FusedLocationProviderClient,
    weatherHomeViewModel: WeatherHomeViewModel
) {
    client.getCurrentLocation(Priority.PRIORITY_HIGH_ACCURACY, null).addOnSuccessListener {
        if (it == null) return@addOnSuccessListener
        weatherHomeViewModel.setLocation(it.latitude, it.longitude)
        weatherHomeViewModel.getWeatherData()
    }
}


fun checkAndRequestPermission(
    context: Context,
    launcher: ManagedActivityResultLauncher<String, Boolean>,
    onGranted: () -> Unit
) {
    val isPermissionGranted = ContextCompat.checkSelfPermission(
        context, android.Manifest.permission.ACCESS_FINE_LOCATION
    ) == PackageManager.PERMISSION_GRANTED
    if (!isPermissionGranted) {
        launcher.launch(android.Manifest.permission.ACCESS_FINE_LOCATION)
    } else {
        onGranted()
    }
}



fun checkGpsSettings(
    context: Context,
    locationSettingsLauncher:  ManagedActivityResultLauncher<IntentSenderRequest, ActivityResult>,
    onSuccess: () -> Unit
) {
    val locationRequest = LocationRequest.Builder(Priority.PRIORITY_HIGH_ACCURACY, 5000)
        .setMinUpdateIntervalMillis(2000)
        .build()
    val builder = LocationSettingsRequest.Builder()
        .addLocationRequest(locationRequest)
    val client: SettingsClient = LocationServices.getSettingsClient(context)
    client.checkLocationSettings(builder.build())
        .addOnSuccessListener {
            onSuccess()
        }.addOnFailureListener {
            if (it is ResolvableApiException) {
                try {
                    val intentSenderRequest = IntentSenderRequest.Builder(it.resolution.intentSender).build()
                    locationSettingsLauncher.launch(intentSenderRequest)
                } catch (e: IntentSender.SendIntentException) {

                }
            }
        }
}