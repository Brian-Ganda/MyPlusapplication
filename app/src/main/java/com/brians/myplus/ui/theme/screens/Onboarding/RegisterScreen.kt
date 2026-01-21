package com.brians.myplus.ui.theme.screens.Onboarding


import android.graphics.Outline
import android.util.Patterns
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Color.Companion.Transparent
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.brians.myplus.ui.theme.MyplusTheme
import com.brians.myplus.R
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AccountCircle
import androidx.compose.material.icons.rounded.Lock

@Composable
fun RegisterScreen(navController: NavHostController, paddingValues: PaddingValues) {
    var name by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var confirmPassword by remember { mutableStateOf("") }
    var passwordVisible by remember { mutableStateOf(false) }
    var confirmPasswordVisible by remember { mutableStateOf(false) }

    var nameError by remember { mutableStateOf("") }
    var emailError by remember { mutableStateOf("") }
    var passwordError by remember { mutableStateOf("") }
    var confirmPasswordError by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(paddingValues),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Create Account",
            fontSize = 24.sp,
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 25.dp, top = 15.dp),
            textAlign = TextAlign.Start,
            fontWeight = FontWeight.ExtraBold
        )

        Spacer(modifier = Modifier.height(10.dp))

        Text(
            text = "Please Enter your Details",
            fontSize = 18.sp,
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 25.dp),
            textAlign = TextAlign.Start,
            fontWeight = FontWeight.Light
        )

        Spacer(modifier = Modifier.height(10.dp))

        // Name TextField
        TextField(
            value = name,
            onValueChange = { name = it },
            label = {
                Text(
                    text = nameError.ifEmpty { "Name" },
                    color = if (nameError.isNotEmpty()) Color.Red else Color.Blue
                )
            },
            leadingIcon = {
                Icon(Icons.Rounded.AccountCircle, contentDescription = "")
            },
            shape = RoundedCornerShape(8.dp),
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 4.dp, horizontal = 20.dp),
            colors = TextFieldDefaults.colors(
                focusedIndicatorColor = Color.Transparent,
                unfocusedIndicatorColor = Color.Transparent
            )
        )

        Spacer(modifier = Modifier.height(8.dp))

        // Email TextField
        TextField(
            value = email,
            onValueChange = { email = it },
            label = {
                Text(
                    text = emailError.ifEmpty { "Email" },
                    color = if (emailError.isNotEmpty()) Color.Red else Color.Blue
                )
            },
            leadingIcon = {
                Icon(Icons.Rounded.AccountCircle, contentDescription = "")
            },
            shape = RoundedCornerShape(8.dp),
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 4.dp, horizontal = 20.dp),
            colors = TextFieldDefaults.colors(
                focusedIndicatorColor = Color.Transparent,
                unfocusedIndicatorColor = Color.Transparent
            )
        )

        Spacer(modifier = Modifier.height(8.dp))

        // Password TextField
        TextField(
            value = password,
            onValueChange = { password = it },
            label = {
                Text(
                    text = passwordError.ifEmpty { "Password" },
                    color = if (passwordError.isNotEmpty()) Color.Red else Color.Blue
                )
            },
            leadingIcon = {
                Icon(Icons.Rounded.Lock, contentDescription = "")
            },
            visualTransformation = if (passwordVisible) VisualTransformation.None else PasswordVisualTransformation(),
            trailingIcon = {
                val image = if (passwordVisible)
                    painterResource(R.drawable.outline_visibility_off_24)
                else
                    painterResource(R.drawable.outline_visibility_24)

                Icon(
                    painter = image,
                    contentDescription = "Toggle password visibility",
                    modifier = Modifier.clickable {
                        passwordVisible = !passwordVisible
                    }
                )
            },
            shape = RoundedCornerShape(8.dp),
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 4.dp, horizontal = 20.dp),
            colors = TextFieldDefaults.colors(
                focusedIndicatorColor = Color.Transparent,
                unfocusedIndicatorColor = Color.Transparent
            )
        )

        Spacer(modifier = Modifier.height(8.dp))

        // Confirm Password TextField
        TextField(
            value = confirmPassword,
            onValueChange = { confirmPassword = it },
            label = {
                Text(
                    text = confirmPasswordError.ifEmpty { "Confirm Password" },
                    color = if (confirmPasswordError.isNotEmpty()) Color.Red else Color.Blue
                )
            },
            leadingIcon = {
                Icon(Icons.Rounded.Lock, contentDescription = "")
            },
            visualTransformation = if (confirmPasswordVisible) VisualTransformation.None else PasswordVisualTransformation(),
            trailingIcon = {
                val image = if (confirmPasswordVisible)
                    painterResource(R.drawable.outline_visibility_off_24)
                else
                    painterResource(R.drawable.outline_visibility_24)

                Icon(
                    painter = image,
                    contentDescription = "Toggle password visibility",
                    modifier = Modifier.clickable {
                        confirmPasswordVisible = !confirmPasswordVisible
                    }
                )
            },
            shape = RoundedCornerShape(8.dp),
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 4.dp, horizontal = 20.dp),
            colors = TextFieldDefaults.colors(
                focusedIndicatorColor = Color.Transparent,
                unfocusedIndicatorColor = Color.Transparent
            )
        )

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = {
                // Validation logic
                nameError = if (name.isBlank()) "Name is Required" else ""
                emailError = if (email.isBlank()) "Email is Required"
                else if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) "Enter a valid email address" else ""
                passwordError = if (password.isBlank()) "Password is required" else ""
                confirmPasswordError = if (confirmPassword.isBlank()) "Confirm password is required"
                else if (password != confirmPassword) "Passwords do not match" else ""

                if (nameError.isEmpty() && emailError.isEmpty() && passwordError.isEmpty() && confirmPasswordError.isEmpty()) {
                    // Handle registration
                }
            }
        ) {
            Text(text = "Register")
        }

        Spacer(modifier = Modifier.height(8.dp))
        // Transition to login screen
        TextButton(onClick = { navController.navigate("login") }) {
            Text("Already have an account? Login")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun RegisterScreenPreview(){
    MyplusTheme() {
        RegisterScreen(navController = rememberNavController(), paddingValues = null!!)









































//import android.graphics.Outline
//import android.util.Patterns
//import androidx.compose.foundation.clickable
//import androidx.compose.foundation.layout.Column
//import androidx.compose.foundation.layout.PaddingValues
//import androidx.compose.foundation.layout.Spacer
//import androidx.compose.foundation.layout.fillMaxSize
//import androidx.compose.foundation.layout.fillMaxWidth
//import androidx.compose.foundation.layout.height
//import androidx.compose.foundation.layout.padding
//import androidx.compose.foundation.shape.RoundedCornerShape
//import androidx.compose.material3.Button
//import androidx.compose.material3.Icon
//import androidx.compose.material3.OutlinedTextField
//import androidx.compose.material3.Text
//import androidx.compose.material3.TextButton
//import androidx.compose.material3.TextField
//import androidx.compose.material3.TextFieldDefaults
//import androidx.compose.runtime.Composable
//import androidx.compose.runtime.getValue
//import androidx.compose.runtime.mutableStateOf
//import androidx.compose.runtime.remember
//import androidx.compose.runtime.setValue
//import androidx.compose.ui.Alignment
//import androidx.compose.ui.Modifier
//import androidx.compose.ui.graphics.Color
//import androidx.compose.ui.graphics.Color.Companion.Transparent
//import androidx.compose.ui.res.painterResource
//import androidx.compose.ui.text.font.FontWeight
//import androidx.compose.ui.text.input.PasswordVisualTransformation
//import androidx.compose.ui.text.input.VisualTransformation
//import androidx.compose.ui.text.style.TextAlign
//import androidx.compose.ui.tooling.preview.Preview
//import androidx.compose.ui.unit.dp
//import androidx.compose.ui.unit.sp
//import androidx.navigation.NavController
//import androidx.navigation.NavHostController
//import androidx.navigation.compose.rememberNavController
//import com.brians.myplus.ui.theme.MyplusTheme
//import com.brians.myplus.R
//import androidx.compose.material.icons.Icons
//import androidx.compose.material.icons.rounded.AccountCircle
//import androidx.compose.material.icons.rounded.Lock
//
//
//@Composable
//
//fun RegisterScreen(navController: NavHostController, paddingValues: PaddingValues){
//    var name by remember { mutableStateOf("") }
//    var email by remember { mutableStateOf("") }
//    var password by remember { mutableStateOf("") }
//    var confirmPassword by remember { mutableStateOf("") }
//    var passwordVisible by remember { mutableStateOf("") }
//    var confirmPasswordVisible by remember { mutableStateOf("") }
//
//    var nameError by remember { mutableStateOf("") }
//    var emailError by remember { mutableStateOf("") }
//    var passwordError by remember { mutableStateOf("") }
//    var confirmPasswordError by remember { mutableStateOf("") }
//
//
//    Column(
//        modifier = Modifier.fillMaxSize().padding(paddingValues),
//        horizontalAlignment = Alignment.CenterHorizontally
//    ) {
//        Text(text= "Create Account",
//            fontSize = 24.sp,
//            modifier = Modifier.fillMaxWidth().padding(start = 25.dp, top = 15.dp),
//            textAlign = TextAlign.Start,
//            fontWeight = FontWeight.ExtraBold)
//
//        Spacer(modifier = Modifier.height(10.dp))
//
//        Text(text= "Please Enter your Details",
//            fontSize = 18.sp,
//            modifier = Modifier.fillMaxWidth().padding(start = 25.dp),
//            textAlign = TextAlign.Start,
//            fontWeight = FontWeight.Light)
//
//        Spacer(modifier = Modifier.height(10.dp))
//
//        TextField(
//            value = name,
//            onValueChange = {name = it},
//            label = {Text(nameError.ifEmpty { "Email" }, color = if (nameError.isNotEmpty() ) Color.Companion.Red else Color.Companion.Blue) },
//            leadingIcon = {
//                Icon(Icons.Rounded.AccountCircle,
//                    contentDescription = "")
//            },
//            shape = RoundedCornerShape(8.dp),
//            modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp, horizontal = 20.dp),
//            colors = TextFieldDefaults.colors(
//                focusedIndicatorColor = Transparent,
//                unfocusedIndicatorColor = Transparent
//            )
//        )
//
//        Spacer(modifier = Modifier.height(8.dp))
//
//        TextField(
//            value = email,
//            onValueChange = {email = it},
//            label = {Text(emailError.ifEmpty { "Email" }, color = if (emailError.isNotEmpty() ) Color.Companion.Red else Color.Companion.Blue)},
//            leadingIcon = {
//                Icon(Icons.Rounded.AccountCircle,
//                    contentDescription = "")
//            },
//            shape = RoundedCornerShape(8.dp),
//            modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp, horizontal = 20.dp),
//            colors = TextFieldDefaults.colors(
//                focusedIndicatorColor = Transparent,
//                unfocusedIndicatorColor = Transparent
//            )
//        )
//
//        Spacer(modifier = Modifier.height(8.dp))
////name TextField
//
//        TextField(
//            value = password,
//            onValueChange = {password = it},
//            label = {Text(passwordError.ifEmpty { "password" },  color = if(passwordError.isNotEmpty() ) Color.Companion.Red else Color.Companion.Blue)},
//            leadingIcon = {
//                Icon(Icons.Rounded.Lock,contentDescription = "")
//            },
//            visualTransformation = if(passwordVisible) VisualTransformation.None else PasswordVisualTransformation,
//            trailingIcon = {
//                val image = if (passwordVisible)
//                    painterResource(R.drawable.outline_visibility_off_24)
//                else painterResource(R.drawable.outline_visibility_24)
//
//                Icon(
//                    painter = image,
//                    contentDescription = "",
//                    modifier = Modifier.clickable(passwordVisible = !passwordVisible)
//                )
//
//            },
//            shape = RoundedCornerShape(8.dp),
//            modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp, horizontal = 20.dp),
//            colors = TextFieldDefaults.colors(
//                focusedIndicatorColor = Transparent,
//                unfocusedIndicatorColor =  Transparent
//            )
//        )
//
//        Spacer(modifier = Modifier.height(8.dp))
//
//        TextField(
//            value = confirmPassword,
//            onValueChange = {confirmPassword = it},
//            label = {Text(confirmPasswordError.ifEmpty { "confirmPassword" }, color = if(confirmPasswordError.isNotEmpty() ) Color.Companion.Red else Color.Companion.Blue)},
//            leadingIcon = {
//                Icon(Icons.Rounded.Lock,contentDescription = "")
//            },
//            visualTransformation = if(confirmPasswordError) VisualTransformation.None else PasswordVisualTransformation,
//            trailingIcon = {
//                val image = if (confirmPasswordVisible)
//                    painterResource(R.drawable.outline_visibility_off_24)
//                else painterResource(R.drawable.outline_visibility_24)
//
//                Icon(
//                    painter = image,
//                    contentDescription = "",
//                    modifier = Modifier.clickable{confirmPasswordVisible = !confirmPasswordVisible}
//                )
//
//            },
//            shape = RoundedCornerShape(8.dp),
//            modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp, horizontal = 20.dp),
//            colors = TextFieldDefaults.colors(
//                focusedIndicatorColor = Transparent,
//                unfocusedIndicatorColor =  Transparent
//            )
//        )
//
//        Spacer(modifier = Modifier.height(16.dp))
//
//        Button(onClick = {
//            nameError = if (name.isBlank())"Name is Required" else ""
//            emailError =  if (email.isBlank()) "Email is Required"
//            else if (!Patterns.EMAIL_ADDRESS.matcher(email).matches())
//                "Enter a valid email address" else ""
//            passwordError = if (password.isBlank())"password is required" else ""
//            confirmPasswordError = if (confirmPassword.isBlank()) "Confirm password is required"
//            else ( if(password !=confirmPassword)"password do not match" else "")
//
//            if(nameError.isEmpty() && emailError.isEmpty() && passwordError.isEmpty() && confirmPasswordError.isEmpty()) {
////                    handle register logic here ( only if all checks pass)
//            }
//
//        })
//        {
//            Text(text = "Register")
//        }
//
//        Spacer(modifier = Modifier.height(8.dp))
////to enable seamless transition through auth screens
//        TextButton(onClick = {navController.navigate("login")}) {
//            Text("Already have an account?Login")
//        }
//
//
//
//
//    }
//
//}
//@Preview(showBackground = true)
//@Composable
//fun RegisterScreenPreview(){
//    MyplusTheme() {
//        RegisterScreen(navController = rememberNavController(), paddingValues = null!!)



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
//import com.brians.myplus.ui.theme.navigation.LOGIN_URL
//
//
//@Composable
//
//fun RegisterScreen(navController: NavHostController){
//    Column(modifier = Modifier.fillMaxSize(), horizontalAlignment = Alignment.CenterHorizontally){
//        Spacer(modifier = Modifier.height(50.dp))
//        var name by remember { mutableStateOf("") }
//        var email by remember { mutableStateOf("") }
//        var password by remember { mutableStateOf("") }
//        var confirmPassword by remember { mutableStateOf("") }
//        var passwordVisible by remember { mutableStateOf("") }
//        var confirmPasswordVisible by remember { mutableStateOf("") }
//
//        var nameError by remember { mutableStateOf("") }
//        var emailError by remember { mutableStateOf("") }
//        var passwordError by remember { mutableStateOf("") }
//        var confirmPasswordError by remember { mutableStateOf("") }
//
//
//
//
//
//        val context = LocalContext.current
//
//        OutlinedTextField(
//            value = name,
//            onValueChange = {name = it},
//            label = { Text(text = "Enter name...") },
//            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text)
//        )
//        Spacer(modifier = Modifier.height(50.dp))
//
//        OutlinedTextField(
//            value = email,
//            onValueChange = {email = it},
//            label = { Text(text = "Enter email...") },
//            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email)
//        )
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
//            authViewModel.register(name,email,password)
//        }) {
//            Text(text = "Register")
//        }
//
//        Spacer(modifier = Modifier.height(50.dp))
//
//        Button(onClick = {
//            navController.navigate(LOGIN_URL)
//
//        }) {
//            Text(text = "Already Registered? Login.")
//        }
//
//
//
//    }
//
//
//}
//@Composable
//@Preview(showBackground = true)
//fun RegisterScreenPreview(){
//    MyplusTheme() {
//        RegisterScreen(navController = rememberNavController())
//    }
//}