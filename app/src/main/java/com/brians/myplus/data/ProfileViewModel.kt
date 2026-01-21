package com.brians.myplus.data


import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import com.brians.myplus.R

// Data class for profile data
data class ProfileData(
    val profilePicResId: Int, // Resource ID for profile picture
    val name: String,
    val email: String,
    val phone: String,
    val country: String
)

class ProfileViewModel : ViewModel() {

    // MutableStateFlow for profile data
    private val _profileData = MutableStateFlow<ProfileData>(
        ProfileData(
            profilePicResId = R.drawable.profile_pic, // default image resource
            name = "John Doe",
            email = "johndoe@example.com",
            phone = "1234567890",
            country = "United States"
        )
    )
    val profileData: StateFlow<ProfileData> = _profileData

    // Functions to update profile fields
    fun updateName(newName: String) {
        val currentData = _profileData.value
        _profileData.value = currentData.copy(name = newName)
    }

    fun updateEmail(newEmail: String) {
        val currentData = _profileData.value
        _profileData.value = currentData.copy(email = newEmail)
    }

    fun updatePhone(newPhone: String) {
        val currentData = _profileData.value
        _profileData.value = currentData.copy(phone = newPhone)
    }

    fun updateCountry(newCountry: String) {
        val currentData = _profileData.value
        _profileData.value = currentData.copy(country = newCountry)
    }

    fun updateProfilePic(resId: Int) {
        val currentData = _profileData.value
        _profileData.value = currentData.copy(profilePicResId = resId)
    }

    // Function to save profile data (simulate saving to server or database)
    fun saveProfile() {
        viewModelScope.launch {
            // Implement actual save logic here (e.g., API call)
            // For now, simulate save with a print statement
            println("Profile data saved: ${_profileData.value}")
        }
    }
}






























//import androidx.lifecycle.LiveData
//import androidx.lifecycle.MutableLiveData
//import androidx.lifecycle.ViewModel
//
//class ProfileViewModel : ViewModel() {
//    private val _name = MutableLiveData<String>("")
//    val name: LiveData<String> = _name
//
//    private val _email = MutableLiveData<String>("")
//    val email: LiveData<String> = _email
//
//    private val _phone = MutableLiveData<String>("")
//    val phone: LiveData<String> = _phone
//
//    private val _country = MutableLiveData<String>("")
//    val country: LiveData<String> = _country
//
//    // You can add methods to update the data
//    fun setName(name: String) {
//        _name.value = name
//    }
//
//    fun setEmail(email: String) {
//        _email.value = email
//    }
//
//    fun setPhone(phone: String) {
//        _phone.value = phone
//    }
//
//    fun setCountry(country: String) {
//        _country.value = country
//    }
//}
//

//import androidx.lifecycle.ViewModel
//import kotlinx.coroutines.flow.MutableStateFlow
//import kotlinx.coroutines.flow.StateFlow
//
///**
// * Data model representing a user profile.
// *
// * @property name The name of the user.
// * @property email The email of the user.
// * @property phone The phone number of the user.
// * @property age The age of the user.
// * @property gender The gender of the user.
// * @property hobbies A list of hobbies of the user.
// * @property notificationsEnabled Whether notifications are enabled for the user.
// * @property profilePicture The resource ID of the user's profile picture (nullable).
// */
//data class UserProfile(
//    val name: String = "", // User's name
//    val email: String = "", // User's email
//    val phone: String = "", // User's phone number
//    val age: Int = 0, // User's age
//    val gender: String = "Male", // User's gender
//    val hobbies: List<String> = emptyList(), // List of hobbies
//    val notificationsEnabled: Boolean = false, // Notifications preference
//    val profilePicture: Int? = null // Resource ID for the profile picture (nullable)
//)
//
///**
// * ViewModel for managing the user profile state.
// */
//class ProfileViewModel : ViewModel() {
//    // MutableStateFlow to hold the user profile data
//    private val _userProfile = MutableStateFlow(UserProfile())
//
//    // Expose the user profile as a StateFlow for observation
//    val userProfile: StateFlow<UserProfile> get() = _userProfile
//
//    /**
//     * Updates the user profile with new data.
//     *
//     * @param profile The new user profile data. If null, resets to the default profile.
//     */
//    fun setUserProfile(profile: UserProfile?) {
//        _userProfile.value = profile ?: UserProfile() // Reset to default if null
//    }
//}
//
