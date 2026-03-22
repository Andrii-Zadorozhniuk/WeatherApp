package com.example.weatherapp.customuis

import androidx.annotation.DrawableRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.BlurredEdgeTreatment
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.blur
import androidx.compose.ui.graphics.BlendMode
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp

@Composable
fun AppBackground(
    @DrawableRes photoId: Int,
    modifier: Modifier = Modifier) {
    Image(
        painter = painterResource(photoId),
        contentDescription = null,
        colorFilter = ColorFilter.tint(
            color = Color.Black.copy(alpha = 0.35f),
            blendMode = BlendMode.SrcOver
        ),
        contentScale = ContentScale.Crop,
        modifier = modifier
            .background(Color.Black)
            .blur(
                radius = 3.dp,
                edgeTreatment = BlurredEdgeTreatment.Unbounded
            ).fillMaxSize()
    )
}