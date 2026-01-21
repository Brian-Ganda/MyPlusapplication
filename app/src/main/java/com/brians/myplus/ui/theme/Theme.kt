package com.brians.myplus.ui.theme

import android.app.Activity
import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import com.brians.myplus.ui.theme.theme.BackgroundColorLight
import com.brians.myplus.ui.theme.theme.ErrorLight
import com.brians.myplus.ui.theme.theme.OnBackgroundColorLight
import com.brians.myplus.ui.theme.theme.OnErrorLight
import com.brians.myplus.ui.theme.theme.OnPrimaryColorLight
import com.brians.myplus.ui.theme.theme.OnSurfaceLight
import com.brians.myplus.ui.theme.theme.OnSurfaceVariantLight
import com.brians.myplus.ui.theme.theme.OnTertiaryContainerLight
import com.brians.myplus.ui.theme.theme.Pink40
import com.brians.myplus.ui.theme.theme.PrimaryColorLight
import com.brians.myplus.ui.theme.theme.PurpleGrey40
import com.brians.myplus.ui.theme.theme.SurfaceVariantLight
import com.brians.myplus.ui.theme.theme.TertiaryContainerLight

private val DarkColorScheme = darkColorScheme(
    primary = Purple80,
    secondary = PurpleGrey80,
    tertiary = Pink80
)

private val LightColorScheme = lightColorScheme(
    primary = PrimaryColorLight,
    secondary = PurpleGrey40,
    tertiary = Pink40,
    onPrimary = OnPrimaryColorLight,
    onBackground = OnBackgroundColorLight,
    background = BackgroundColorLight,
    surfaceVariant = SurfaceVariantLight,
    onSurface = OnSurfaceLight,
    onSurfaceVariant = OnSurfaceVariantLight,
    tertiaryContainer = TertiaryContainerLight,
    onTertiaryContainer = OnTertiaryContainerLight,
    errorContainer = ErrorLight,
    onErrorContainer = OnErrorLight


    /* Other default colors to override
    background = Color(0xFFFFFBFE),
    surface = Color(0xFFFFFBFE),
    onPrimary = Color.White,
    onSecondary = Color.White,
    onTertiary = Color.White,
    onBackground = Color(0xFF1C1B1F),










    onSurface = Color(0xFF1C1B1F),
    */
)

@Composable
fun MyplusTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    // Dynamic color is available on Android 12+
    dynamicColor: Boolean = true,
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }

        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}