package com.brians.myplus.ui.theme.screens.Onboarding

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.brians.myplus.data.AuthViewModel
import com.brians.myplus.ui.theme.MyplusTheme
import com.brians.myplus.ui.theme.navigation.CAMPAIGN_SCREEN_URL
import com.brians.myplus.ui.theme.navigation.DONATIONS_SCREEN_URL
import com.brians.myplus.ui.theme.navigation.PROFILE_SCREEN_URL


@Composable

fun HomeScreen(navController: NavHostController){
    Column(modifier = Modifier.fillMaxSize(), horizontalAlignment = Alignment.CenterHorizontally){
        Spacer(modifier = Modifier.height(50.dp))
        val context = LocalContext.current

        Text(text = "Welcome Home")

        Button(onClick = {
            navController.navigate(PROFILE_SCREEN_URL)
        }) {
            Text(text = "Profile")
        }

        Spacer(modifier = Modifier.height(50.dp))

        Button(onClick = {
            navController.navigate(CAMPAIGN_SCREEN_URL)

        }) {
            Text(text = "View Campaigns")
        }

        Spacer(modifier = Modifier.height(50.dp))

        Button(onClick = {
            navController.navigate(DONATIONS_SCREEN_URL)

        }) {
            Text(text = "Donations")
        }
        Spacer(modifier = Modifier.height(50.dp))

        Button(onClick = {
            val authViewModel = AuthViewModel(navController, context)
            authViewModel.logout()
        }) {
            Text(text = "logout")
        }
    }


}


@Composable
@Preview(showBackground = true)
fun HomeScreenPreview(){
    MyplusTheme() {
        HomeScreen(navController = rememberNavController())
    }
}