package com.brians.myplus.ui.theme.screens.Donations

import android.widget.Toast
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp

@Composable
fun DonationsScreen() {
    val context = LocalContext.current
    val projects = listOf("Select Project", "Clean Water Initiative", "Education Fund", "Healthcare Support")
    var selectedProject by remember { mutableStateOf("Select Project") }
    var donationAmount by remember { mutableStateOf("") }
    var cardNumber by remember { mutableStateOf("") }
    var expiryDate by remember { mutableStateOf("") }
    var cvv by remember { mutableStateOf("") }

    Column(modifier = Modifier.padding(16.dp)) {
        // Project dropdown
        DropdownMenu(
            options = projects,
            selectedOption = selectedProject,
            onOptionSelected = { selectedProject = it }
        )
        Spacer(modifier = Modifier.height(8.dp))
        // Donation amount
        OutlinedTextField(
            value = donationAmount,
            onValueChange = { donationAmount = it },
            label = { Text("Donation Amount") }
        )
        Spacer(modifier = Modifier.height(8.dp))
        // Card number
        OutlinedTextField(
            value = cardNumber,
            onValueChange = { cardNumber = it },
            label = { Text("Card Number") }
        )
        Spacer(modifier = Modifier.height(8.dp))
        // Expiry date
        OutlinedTextField(
            value = expiryDate,
            onValueChange = { expiryDate = it },
            label = { Text("Expiry Date") }
        )
        Spacer(modifier = Modifier.height(8.dp))
        // CVV
        OutlinedTextField(
            value = cvv,
            onValueChange = { cvv = it },
            label = { Text("CVV") }
        )
        Spacer(modifier = Modifier.height(16.dp))
        Button(onClick = {
            if (selectedProject == "Select Project") {
                Toast.makeText(context, "Please select a project to donate to.", Toast.LENGTH_SHORT).show()
                return@Button
            }
            if (donationAmount.isEmpty() || cardNumber.isEmpty() || expiryDate.isEmpty() || cvv.isEmpty()) {
                Toast.makeText(context, "Please fill in all fields.", Toast.LENGTH_SHORT).show()
                return@Button
            }
            Toast.makeText(context, "Donating $$donationAmount to $selectedProject...", Toast.LENGTH_SHORT).show()
        }) {
            Text("Donate")
        }
    }
}