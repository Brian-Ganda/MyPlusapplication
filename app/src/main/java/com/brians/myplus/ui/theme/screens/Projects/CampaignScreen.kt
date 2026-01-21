package com.brians.myplus.ui.theme.screens.Projects

import ads_mobile_sdk.h6
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.*
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.brians.myplus.data.CampaignViewModel
import com.brians.myplus.R

// Sample data class for Campaign
data class Campaign(
    val id: Int,
    val title: String,
    val description: String,
    val goalAmount: String,
    val currentAmount: String,
    val imageRes: Int // Replace with your image resource
)

@Composable
fun CampaignsScreen(viewModel: CampaignViewModel = viewModel()) {
    var campaigns by viewModel.campaigns.collectAsState()
    var showDialog by remember { mutableStateOf(false) }

    Scaffold(topBar = {
            TopAppBar(
                title = { Text("Campaigns") },
                backgroundColor = MaterialTheme.colors.primary
            )
        },
        floatingActionButton = {
            FloatingActionButton(onClick = { showDialog = true }) {
                Text("+")
            }
        }
    ) { paddingValues ->
        LazyColumn(
            contentPadding = paddingValues,


            modifier = Modifier.fillMaxSize()
        ) {
            items(campaigns) { campaign ->
                CampaignCard(campaign)
            }
        }

        if (showDialog) {
            AddCampaignDialog(
                onAdd = { newCampaign ->
                    campaigns = campaigns + newCampaign
                    showDialog = false
                },
                onDismiss = { showDialog = false }
            )
        }
    }
}

@Composable
fun CampaignCard(campaign: Campaign) {
    Card(
        shape = MaterialTheme.shapes.medium,
        elevation = 4.dp,
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Image(
                painter = painterResource(id = campaign.imageRes),
                contentDescription = campaign.title,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(180.dp)
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = campaign.title,
                style = MaterialTheme.typography.h6.copy(fontWeight = FontWeight.Bold)
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = campaign.description,
                style = MaterialTheme.typography.body2
            )
            Spacer(modifier = Modifier.height(8.dp))
            val progress = campaign.currentAmount.removePrefix("$").toFloat() /
                    campaign.goalAmount.removePrefix("$").toFloat()
            LinearProgressIndicator(
                progress = progress,
                modifier = Modifier.fillMaxWidth(),
                color = MaterialTheme.colors.primary
            )
            Spacer(modifier = Modifier.height(4.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(text = "Raised: ${campaign.currentAmount}")
                Text(text = "Goal: ${campaign.goalAmount}")
            }
        }
    }
}

@Composable
fun AddCampaignDialog(onAdd: (Campaign) -> Unit, onDismiss: () -> Unit) {
    var title by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }
    var goalAmount by remember { mutableStateOf("") }
    var currentAmount by remember { mutableStateOf("") }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Add New Campaign") },
        text = {
            Column {
                OutlinedTextField(
                    value = title,
                    onValueChange = { title = it },
                    label = { Text("Title") }
                )
                OutlinedTextField(
                    value = description,
                    onValueChange = { description = it },
                    label = { Text("Description") }
                )
                OutlinedTextField(
                    value = goalAmount,
                    onValueChange = { goalAmount = it },
                    label = { Text("Goal Amount") }
                )
                OutlinedTextField(
                    value = currentAmount,
                    onValueChange = { currentAmount = it },
                    label = { Text("Current Amount") }
                )
            }
        },
        confirmButton = {
            Button(onClick = {
                val newCampaign = Campaign(
                    id = (0..1000).random(),
                    title = title,
                    description = description,
                    goalAmount = goalAmount,
                    currentAmount = currentAmount,
                    imageRes = R.drawable.grass_image // Use a default image or allow input
                )
                onAdd(newCampaign)
            }) {
                Text("Add")
            }
        },
        dismissButton = {
            OutlinedButton(onClick = onDismiss) {
                Text("Cancel")
            }
        }
    )
}

fun sampleCampaigns() = listOf(
    Campaign(1, "Save the Forest", "Help us protect the forest and wildlife.", "$10,000", "$4,500", R.drawable.forest_wildlife),
    Campaign(2, "Support Education", "Fund scholarships for students.", "$20,000", "$12,300", R.drawable.student_scholarship),
    Campaign(3, "Clean Water Initiative", "Bring clean water to communities.", "$15,000", "$7,800", R.drawable.clean_water)
)
































































































