package com.brians.myplus.ui.theme.screens.profile

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.brians.myplus.data.ProfileViewModel

@Composable
fun ProfileScreen(viewModel: ProfileViewModel) {
    val profileData by viewModel.profileData.collectAsState()

    // State variables for editable fields
    var name by remember { mutableStateOf(profileData.name) }
    var email by remember { mutableStateOf(profileData.email) }
    var phone by remember { mutableStateOf(profileData.phone) }
    var country by remember { mutableStateOf(profileData.country) }

    // Observe changes in profileData to update local states
    LaunchedEffect(profileData) {
        name = profileData.name
        email = profileData.email
        phone = profileData.phone
        country = profileData.country
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Profile picture
        Image(
            painter = painterResource(id = profileData.profilePicResId),
            contentDescription = "Profile Picture",
            modifier = Modifier
                .size(120.dp)
                .clip(CircleShape)
        )
        Spacer(modifier = Modifier.height(16.dp))
        // Name TextField
        OutlinedTextField(
            value = name,
            onValueChange = {
                name = it
                viewModel.updateName(it)
            },
            label = { Text("Name") },
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(8.dp))
        // Email TextField
        OutlinedTextField(
            value = email,
            onValueChange = {
                email = it
                viewModel.updateEmail(it)
            },
            label = { Text("Email") },
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(8.dp))
        // Phone TextField
        OutlinedTextField(
            value = phone,
            onValueChange = {
                phone = it
                viewModel.updatePhone(it)
            },
            label = { Text("Phone") },
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(8.dp))
        // Country TextField
        OutlinedTextField(
            value = country,
            onValueChange = {
                country = it
                viewModel.updateCountry(it)
            },
            label = { Text("Country") },
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(16.dp))
        // Save Button
        Button(
            onClick = { viewModel.saveProfile() },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Save Profile")
        }
    }
}






























//import android.os.Bundle
//import android.view.View
//import android.widget.Button
//import android.widget.EditText
//import android.widget.ImageView
//import android.widget.TextView
//import androidx.appcompat.app.AppCompatActivity
//import com.brians.myplus.R
//
//class ProfileScreen : AppCompatActivity() {
//    private lateinit var profilePicImageView: ImageView
//    private lateinit var nameEditText: EditText
//    private lateinit var emailEditText: EditText
//    private lateinit var phoneEditText: EditText
//    private lateinit var countryEditText: EditText
//    private lateinit var saveButton: Button
//    private lateinit var cancelButton: Button
//
//    override fun onCreate(savedInstanceState: Bundle?) {
//        super.onCreate(savedInstanceState)
//        setContentView(R.layout.profile_screen)
//
//        // Initialize UI components
//        profilePicImageView = findViewById(R.id.profile_pic_image_view)
//        nameEditText = findViewById(R.id.name_edit_text)
//        emailEditText = findViewById(R.id.email_edit_text)
//        phoneEditText = findViewById(R.id.phone_edit_text)
//        countryEditText = findViewById(R.id.country_edit_text)
//        saveButton = findViewById(R.id.save_button)
//        cancelButton = findViewById(R.id.cancel_button)
//
//        // Set up profile data
//        val profileData = getProfileData() // Assume this function returns a ProfileData object
//        profilePicImageView.setImageResource(profileData.profilePic)
//        nameEditText.setText(profileData.name)
//        emailEditText.setText(profileData.email)
//        phoneEditText.setText(profileData.phone)
//        countryEditText.setText(profileData.country)
//
//        // Set up save button click listener
//        saveButton.setOnClickListener {
//            val updatedProfileData = ProfileData(
//                profilePic = profilePicImageView.drawable,
//                name = nameEditText.text.toString(),
//                email = emailEditText.text.toString(),
//                phone = phoneEditText.text.toString(),
//                country = countryEditText.text.toString()
//            )
//            saveProfileData(updatedProfileData) // Assume this function saves the profile data
//        }
//
//        // Set up cancel button click listener
//        cancelButton.setOnClickListener {
//            finish()
//        }
//    }
//
//    private fun getProfileData(): ProfileData {
//        // Return a ProfileData object with sample data
//        return ProfileData(
//            profilePic = R.drawable.profile_pic,
//            name = "John Doe",
//            email = "johndoe@example.com",
//            phone = "1234567890",
//            country = "United States"
//        )
//    }
//
//    private fun saveProfileData(profileData: ProfileData) {
//        // Save the profile data to the server or database
//        // For simplicity, assume it's saved successfully
//        println("Profile data saved successfully")
//    }
//}
//
//data class ProfileData(
//    val profilePic: Int,
//    val name: String,
//    val email: String,
//    val phone: String,
//    val country: String
//)