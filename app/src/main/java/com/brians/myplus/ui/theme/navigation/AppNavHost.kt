package com.brians.myplus.ui.theme.navigation

import androidx.compose.runtime.Composable
import com.brians.myplus.ui.theme.screens.Onboarding.LoginScreen
import com.brians.myplus.ui.theme.screens.Onboarding.RegisterScreen
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.brians.myplus.ui.theme.screens.Donations.DonationsScreen
import com.brians.myplus.ui.theme.screens.Onboarding.HomeScreen
import com.brians.myplus.ui.theme.screens.Onboarding.SplashScreen
import com.brians.myplus.ui.theme.screens.Projects.CampaignsScreen
import com.brians.myplus.ui.theme.screens.profile.ProfileScreen


@Composable

fun AppNavHost(modifier: Modifier = Modifier, navController: NavHostController = rememberNavController(),
               startDestination: String = LOGIN_URL){
    NavHost(navController = navController, modifier = modifier, startDestination = startDestination){
        composable(LOGIN_URL){
            LoginScreen(navController)

        }
        composable(REGISTER_URL){
            RegisterScreen(navController)

        }
        composable (HOME_SCREEN_URL){
            HomeScreen(navController)

        }
        composable(CAMPAIGN_SCREEN_URL){
            CampaignsScreen(navController)

        }
        composable(SPLASH_SCREEN_URL){
            SplashScreen(navController)
        }
        composable(PROFILE_SCREEN_URL){
            ProfileScreen(navController)
        }
        composable(DONATIONS_SCREEN_URL){
            DonationsScreen(navController)
        }



    }
}

