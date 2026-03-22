package com.example.weatherapp.utils

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.sp
import com.example.weatherapp.ui.theme.Typography

val weatherTypography = androidx.compose.material3.Typography(
    displayLarge = Typography.displayLarge.copy(fontFamily = appFontFamily, color = Color.White, fontSize = 100.sp),
    displayMedium = Typography.displayMedium.copy(fontFamily = appFontFamily, color = Color.White),
    displaySmall = Typography.displaySmall.copy(fontFamily = appFontFamily, color = Color.White),
    titleLarge = Typography.titleLarge.copy(fontFamily = appFontFamily, color = Color.White, fontSize = 26.sp),
    titleMedium = Typography.titleMedium.copy(fontFamily = appFontFamily, color = Color.White, fontSize = 19.sp),
    titleSmall = Typography.titleSmall.copy(fontFamily = appFontFamily, color = Color.White),
    bodyLarge = Typography.bodyLarge.copy(fontFamily = appFontFamily, color = Color.White),
    bodyMedium = Typography.bodyMedium.copy(fontFamily = appFontFamily, color = Color.White),
    bodySmall = Typography.bodySmall.copy(fontFamily = appFontFamily, color = Color.White),
)