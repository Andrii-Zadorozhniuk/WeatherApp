package com.example.weatherapp.utils

import android.util.Log
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

fun formattedDate(dt: Number, pattern: String = "dd/MM/yyyy"): String {
    return SimpleDateFormat(pattern, Locale.getDefault()).format(Date(dt.toLong() * 1000))
}

fun getIconUrl(icon: String): String {
    Log.d("WeatherIcon", icon)
    return "https://openweathermap.org/img/wn/$icon@2x.png"
}