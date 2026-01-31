package com.archaudpatrick.archaudpatrick

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.archaudpatrick.archaudpatrick.ui.theme.ArchaudpatrickTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ArchaudpatrickTheme {
                DashboardScreen(
                    onPatients = { startActivity(Intent(this, PatientsActivity::class.java)) },
                    onReservations = {
                        startActivity(Intent(this, ReservationsActivity::class.java))
                    },
                    onPrivacy = { startActivity(Intent(this, PrivacyActivity::class.java)) }
                )
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun DashboardScreen(
    onPatients: () -> Unit,
    onReservations: () -> Unit,
    onPrivacy: () -> Unit
) {
    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = {
            TopAppBar(
                title = { Text("ClarityCare") }
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Card(modifier = Modifier.fillMaxWidth()) {
                Column(
                    modifier = Modifier.padding(20.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text("Welcome back", style = MaterialTheme.typography.labelLarge)
                    Text(
                        "Your clinic workspace, beautifully organized.",
                        style = MaterialTheme.typography.headlineSmall
                    )
                }
            }

            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                StatChip(label = "Patients", value = "0")
                StatChip(label = "Reservations", value = "0")
            }

            ActionCard(
                title = "Patients",
                subtitle = "Create and manage patient profiles.",
                actionText = "Open patients",
                onClick = onPatients
            )
            ActionCard(
                title = "Reservations",
                subtitle = "Schedule visits and track care needs.",
                actionText = "Open reservations",
                onClick = onReservations
            )
            ActionCard(
                title = "Privacy policy",
                subtitle = "Read how we handle data and confidentiality.",
                actionText = "Open privacy",
                onClick = onPrivacy
            )
        }
    }
}

@Composable
private fun StatChip(label: String, value: String) {
    Card {
        Row(
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(label, style = MaterialTheme.typography.labelMedium)
            Text(value, style = MaterialTheme.typography.titleMedium)
        }
    }
}

@Composable
private fun ActionCard(
    title: String,
    subtitle: String,
    actionText: String,
    onClick: () -> Unit
) {
    Card(modifier = Modifier.fillMaxWidth()) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(title, style = MaterialTheme.typography.titleMedium)
            Text(subtitle, style = MaterialTheme.typography.bodySmall)
            Spacer(modifier = Modifier.height(4.dp))
            Button(onClick = onClick) {
                Text(actionText)
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun DashboardPreview() {
    ArchaudpatrickTheme {
        DashboardScreen(onPatients = {}, onReservations = {}, onPrivacy = {})
    }
}