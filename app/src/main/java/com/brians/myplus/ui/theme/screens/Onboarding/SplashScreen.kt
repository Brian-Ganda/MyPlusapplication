package com.brians.myplus.ui.theme.screens.Onboarding

import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.airbnb.lottie.compose.LottieAnimation
import com.airbnb.lottie.compose.LottieCompositionSpec
import com.airbnb.lottie.compose.LottieConstants
import com.airbnb.lottie.compose.animateLottieCompositionAsState
import com.airbnb.lottie.compose.rememberLottieComposition
import com.brians.myplus.ui.theme.MyplusTheme
import com.brians.myplus.ui.theme.navigation.HOME_SCREEN_URL

import kotlinx.coroutines.delay
import com.brians.myplus.R

@Composable
fun SplashScreen(navController: NavHostController){
    val composition by rememberLottieComposition(LottieCompositionSpec.RawRes(R.raw.splashloader))
    val progress by animateLottieCompositionAsState(composition = composition,
        isPlaying = true,
        iterations = LottieConstants.IterateForever,
        restartOnPlay = true)
    LottieAnimation(modifier = Modifier.size(400.dp),
        composition = composition,
        progress = {progress})

    LaunchedEffect(Unit) {
        delay(4000)
        navController.navigate(HOME_SCREEN_URL)
    }
}


@Composable
@Preview(showBackground = true)
fun SplashScreenPreview(){
    MyplusTheme {
        SplashScreen(navController = rememberNavController())
    }
}