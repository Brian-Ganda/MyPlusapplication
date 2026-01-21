package com.brians.myplus.data



import androidx.lifecycle.ViewModel
import com.brians.myplus.R
import com.brians.myplus.ui.theme.screens.Projects.Campaign
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class CampaignViewModel : ViewModel() {
    private val _campaigns = MutableStateFlow<List<Campaign>>(sampleCampaigns())
    val campaigns: StateFlow<List<Campaign>> = _campaigns

    fun addCampaign(campaign: Campaign) {
        _campaigns.value = _campaigns.value + campaign
    }
}

fun sampleCampaigns() = listOf(
    Campaign(1, "Save the Forest", "Help us protect the forest and wildlife.", "$10,000", "$4,500", R.drawable.forest_wildlife),
    Campaign(2, "Support Education", "Fund scholarships for students.", "$20,000", "$12,300", R.drawable.student_scholarship),
    Campaign(3, "Clean Water Initiative", "Bring clean water to communities.", "$15,000", "$7,800", R.drawable.clean_water)
)