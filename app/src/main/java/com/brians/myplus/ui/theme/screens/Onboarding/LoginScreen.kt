package com.brians.myplus.ui.theme.screens.Onboarding

import android.util.Log
import android.widget.MediaController
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.brians.myplus.ui.theme.MyplusTheme
import com.brians.myplus.R

@Composable
fun LoginScreen(navController: NavHostController){

    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Image(painter = painterResource(id = R.drawable.a), contentDescription = "Login image",
            modifier = Modifier.size(200.dp))

        Text(text = "Welcome Back",
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold)

        Spacer( modifier = Modifier.height(4.dp))

       Text(text = "Login to your Account")

        Spacer( modifier = Modifier.height(16.dp))

        OutlinedTextField(value = "email",
            onValueChange = {email = it},
            label = {
                Text(text = "Email Address")
            })

        Spacer( modifier = Modifier.height(16.dp))

        OutlinedTextField(value = "password",
            onValueChange = {password = it},
            label = {
                Text(text = "Password")
            }, visualTransformation = PasswordVisualTransformation())

        Spacer( modifier = Modifier.height(16.dp))

        Button(onClick = {
            Log.i("credential", "Email: $email Password: $password")
        }) {
            Text(text = "Login")
        }

        Spacer( modifier = Modifier.height(16.dp))

        TextButton(onClick = {}) {
            Text(text = "Forgot Password?")

        }

        Spacer( modifier = Modifier.height(32.dp))

        Text(text = "Or Sign in With")

        Row(
            modifier = Modifier.fillMaxWidth().padding(40.dp),
            horizontalArrangement = Arrangement.SpaceEvenly,

            ) {
            Image(painter = painterResource(id = R.drawable.meta),
                contentDescription = "Meta",
                modifier = Modifier.size(60.dp).clickable{
//                facebook clicked

                }
            )

            Image(painter = painterResource(id = R.drawable.meta),
                contentDescription = "Google",
                modifier = Modifier.size(60.dp).clickable{
//                Google clicked

                }
            )

            Image(painter = painterResource(id = R.drawable.meta),
                contentDescription = "Twitter",
                modifier = Modifier.size(60.dp).clickable{
//                Twitter clicked

                }
            )
        }
    }
}
@Composable
@Preview(showBackground = true)

fun LoginScreenPreview() {
    MyplusTheme(){
        LoginScreen(navController = rememberNavController())
    }
}


//import androidx.compose.foundation.layout.Column
//import androidx.compose.foundation.layout.Spacer
//import androidx.compose.foundation.layout.fillMaxSize
//import androidx.compose.foundation.layout.height
//import androidx.compose.foundation.text.KeyboardOptions
//import androidx.compose.material3.Button
//import androidx.compose.material3.OutlinedTextField
//import androidx.compose.material3.Text
//import androidx.compose.runtime.Composable
//import androidx.compose.runtime.getValue
//import androidx.compose.runtime.mutableStateOf
//import androidx.compose.runtime.remember
//import androidx.compose.runtime.setValue
//import androidx.compose.ui.Alignment
//import androidx.compose.ui.Modifier
//import androidx.compose.ui.platform.LocalContext
//import androidx.compose.ui.text.input.KeyboardType
//import androidx.compose.ui.tooling.preview.Preview
//import androidx.compose.ui.unit.dp
//import androidx.navigation.NavHostController
//import androidx.navigation.compose.rememberNavController
//import com.brians.myplus.data.AuthViewModel
//import com.brians.myplus.ui.theme.MyplusTheme
//import com.brians.myplus.ui.theme.navigation.REGISTER_URL
//
//
//@Composable
//
//fun LoginScreen(navController: NavHostController){
//    Column(modifier = Modifier.fillMaxSize(), horizontalAlignment = Alignment.CenterHorizontally) {
//        Spacer(modifier = Modifier.height(50.dp))
//
//        var email by remember { mutableStateOf("") }
//        var password by remember { mutableStateOf("") }
//        val context = LocalContext.current
//
//
//        OutlinedTextField(
//            value = email,
//            onValueChange = {email = it},
//            label = { Text(text = "Enter email...") },
//            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email)
//        )
//
//        Spacer(modifier = Modifier.height(50.dp))
//
//        OutlinedTextField(
//            value = password,
//            onValueChange = {password = it},
//            label = { Text(text = "Enter password...") },
//            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password)
//        )
//
//        Spacer(modifier = Modifier.height(50.dp))
//
//        Button(onClick = {
//            val authViewModel = AuthViewModel(navController, context)
//            authViewModel.login(email, password)
//        }) {
//            Text(text = "Login")
//        }
//
//        Spacer(modifier = Modifier.height(50.dp))
//
//        Button(onClick = {
//            navController.navigate(REGISTER_URL)
//
//        }) {
//            Text(text = "Register Instead")
//        }
//
//
//    }
//
//
//}
//@Composable
//@Preview(showBackground = true)
//fun LoginScreenPreview(){
//    MyplusTheme() {
//        LoginScreen(navController = rememberNavController())
//    }
//}