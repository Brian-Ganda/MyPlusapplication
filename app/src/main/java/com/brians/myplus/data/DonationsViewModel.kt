package com.brians.myplus.data

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class DonationsViewModel : ViewModel() {

    // List of projects
    private val _projects = listOf("Select Project", "Clean Water Initiative", "Education Fund", "Healthcare Support")
    val projects: List<String> get() = _projects

    // State variables
    private val _selectedProject = MutableStateFlow("Select Project")
    val selectedProject: StateFlow<String> = _selectedProject

    private val _donationAmount = MutableStateFlow("")
    val donationAmount: StateFlow<String> = _donationAmount

    private val _cardNumber = MutableStateFlow("")
    val cardNumber: StateFlow<String> = _cardNumber

    private val _expiryDate = MutableStateFlow("")
    val expiryDate: StateFlow<String> = _expiryDate

    private val _cvv = MutableStateFlow("")
    val cvv: StateFlow<String> = _cvv

    // Event or message to show to the user
    private val _message = MutableStateFlow<String?>(null)
    val message: StateFlow<String?> = _message

    // Functions to update the state
    fun selectProject(project: String) {
        _selectedProject.value = project
    }

    fun updateDonationAmount(amount: String) {
        _donationAmount.value = amount
    }

    fun updateCardNumber(number: String) {
        _cardNumber.value = number
    }

    fun updateExpiryDate(date: String) {
        _expiryDate.value = date
    }

    fun updateCvv(cvvCode: String) {
        _cvv.value = cvvCode
    }

    // Function to handle donation
    fun donate() {
        viewModelScope.launch {
            val project = selectedProject.value
            val amount = donationAmount.value
            val card = cardNumber.value
            val expiry = expiryDate.value
            val cvvCode = cvv.value

            // Basic validation
            if (project == "Select Project") {
                _message.value = "Please select a project to donate to."
                return@launch
            }
            if (amount.isEmpty() || card.isEmpty() || expiry.isEmpty() || cvvCode.isEmpty()) {
                _message.value = "Please fill in all fields."
                return@launch
            }

            // Here you can add actual donation processing logic, API calls, etc.
            _message.value = "Donating \$$amount to $project..."
        }
    }

    // Optional: Clear message after showing
    fun clearMessage() {
        _message.value = null
    }
}













































//import android.os.Bundle
//import android.view.View
//import android.widget.*
//import androidx.activity.viewModels
//import androidx.appcompat.app.AppCompatActivity
//
//class PaymentsScreen : AppCompatActivity() {
//
//    private val viewModel: DonationsViewModel by viewModels()
//
//    override fun onCreate(savedInstanceState: Bundle?) {
//        super.onCreate(savedInstanceState)
//        setContentView(R.layout.payments_screen)
//
//        // Initialize views
//        val projectSpinner = findViewById<Spinner>(R.id.project_spinner)
//        val donationAmountEditText = findViewById<EditText>(R.id.donation_amount_edit_text)
//        val cardNumberEditText = findViewById<EditText>(R.id.card_number_edit_text)
//        val expiryDateEditText = findViewById<EditText>(R.id.expiry_date_edit_text)
//        val cvvEditText = findViewById<EditText>(R.id.cvv_edit_text)
//        val payButton = findViewById<Button>(R.id.pay_button)
//
//        // Setup spinner with projects from ViewModel
//        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, viewModel.projects)
//        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
//        projectSpinner.adapter = adapter
//
//        // Handle spinner selection
//        projectSpinner.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
//            override fun onItemSelected(parent: AdapterView<*>, view: View?, position: Int, id: Long) {
//                viewModel.setSelectedProject(viewModel.projects[position])
//            }
//
//            override fun onNothingSelected(parent: AdapterView<*>) {}
//        }
//
//        // Handle Pay button click
//        payButton.setOnClickListener {
//            val amount = donationAmountEditText.text.toString()
//            val cardNumber = cardNumberEditText.text.toString()
//            val expiryDate = expiryDateEditText.text.toString()
//            val cvv = cvvEditText.text.toString()
//
//            viewModel.setDonationAmount(amount)
//
//            viewModel.processDonation(
//                onSuccess = {
//                    Toast.makeText(this, "Thank you! Your donation was successful.", Toast.LENGTH_LONG).show()
//                    // Clear input fields
//                    donationAmountEditText.text.clear()
//                    cardNumberEditText.text.clear()
//                    expiryDateEditText.text.clear()
//                    cvvEditText.text.clear()
//                    projectSpinner.setSelection(0)
//                },
//                onFailure = {
//                    Toast.makeText(this, "Please select a project and enter all required fields.", Toast.LENGTH_LONG).show()
//                }
//            )
//        }
//    }
//}


//the donations view model

//import androidx.lifecycle.ViewModel
//import androidx.lifecycle.MutableLiveData
//import androidx.lifecycle.LiveData
//
//class DonationsViewModel : ViewModel() {
//
//    // List of projects
//    val projects = listOf("Select Project", "Clean Water Initiative", "Education Fund", "Healthcare Support")
//
//    // Selected project
//    private val _selectedProject = MutableLiveData<String>("Select Project")
//    val selectedProject: LiveData<String> get() = _selectedProject
//
//    // Donation amount
//    private val _donationAmount = MutableLiveData<String>("")
//    val donationAmount: LiveData<String> get() = _donationAmount
//
//    // Functions to update data
//    fun setSelectedProject(project: String) {
//        _selectedProject.value = project
//    }
//
//    fun setDonationAmount(amount: String) {
//        _donationAmount.value = amount
//
//
//    }
//
//    // Function to process donation (simulate or connect to real backend)
//    fun processDonation(
//        onSuccess: () -> Unit,
//        onFailure: () -> Unit
//    ) {
//        val project = _selectedProject.value ?: "Select Project"
//        val amount = _donationAmount.value ?: ""
//
//        if (project == "Select Project" || amount.isEmpty()) {
//            onFailure()
//            return
//        }
//
//        // Here, you would integrate with your payment gateway
//        // For demo purposes, assume success
//        val success = true
//
//        if (success) {
//            onSuccess()
//        } else {
//            onFailure()
//        }
//    }
//}