package com.archaudpatrick.archaudpatrick

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Divider
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.archaudpatrick.archaudpatrick.ui.theme.ARCHAUDPATRICKTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ARCHAUDPATRICKTheme {
                DoctorApp()
            }
        }
    }
}

data class Demand(
    val id: String,
    val patientName: String,
    val reason: String,
    val requestedDate: String,
    val priority: String,
    val status: String
)

data class FollowUp(
    val id: String,
    val patientName: String,
    val lastVisit: String,
    val nextVisit: String,
    val carePlan: String,
    val risk: String
)

private val sampleDemands = listOf(
    Demand(
        id = "D-1024",
        patientName = "Amelie Dupont",
        reason = "Chest discomfort",
        requestedDate = "Today 14:30",
        priority = "High",
        status = "Awaiting"
    ),
    Demand(
        id = "D-1025",
        patientName = "Jean Martin",
        reason = "Blood pressure review",
        requestedDate = "Today 16:15",
        priority = "Medium",
        status = "Scheduled"
    ),
    Demand(
        id = "D-1026",
        patientName = "Sofia Laurent",
        reason = "Diabetes follow-up",
        requestedDate = "Tomorrow 09:00",
        priority = "Low",
        status = "Pending"
    )
)

private val sampleFollowUps = listOf(
    FollowUp(
        id = "F-451",
        patientName = "Hugo Bernard",
        lastVisit = "Jan 18",
        nextVisit = "Feb 02",
        carePlan = "Respiratory therapy adjustment",
        risk = "Medium"
    ),
    FollowUp(
        id = "F-452",
        patientName = "Lina Petit",
        lastVisit = "Jan 22",
        nextVisit = "Jan 31",
        carePlan = "Post-op wound check",
        risk = "High"
    ),
    FollowUp(
        id = "F-453",
        patientName = "Noah Robert",
        lastVisit = "Jan 10",
        nextVisit = "Feb 10",
        carePlan = "Medication adherence review",
        risk = "Low"
    )
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DoctorApp() {
    var searchQuery by rememberSaveable { mutableStateOf("") }
    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text(text = "Doctor Dashboard", fontWeight = FontWeight.SemiBold)
                        Text(
                            text = "Demand tracking and patient follow-up",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            )
        }
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .padding(innerPadding)
                .padding(horizontal = 16.dp, vertical = 12.dp)
                .fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item {
                Card(
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer),
                    shape = RoundedCornerShape(16.dp)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(
                            text = "Quick view",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.SemiBold
                        )
                        Spacer(modifier = Modifier.height(12.dp))
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            MetricBlock(label = "New demands", value = "6")
                            MetricBlock(label = "Follow-ups today", value = "3")
                            MetricBlock(label = "Critical patients", value = "2")
                        }
                    }
                }
            }
            item {
                OutlinedTextField(
                    value = searchQuery,
                    onValueChange = { searchQuery = it },
                    modifier = Modifier.fillMaxWidth(),
                    label = { Text(text = "Search patient, demand, or follow-up") }
                )
            }
            item {
                SectionHeader(
                    title = "Demand queue",
                    subtitle = "Track incoming requests and triage priority"
                )
            }
            items(sampleDemands) { demand ->
                DemandCard(demand)
            }
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.End
                ) {
                    Button(onClick = {}) {
                        Text(text = "Create new demand")
                    }
                }
            }
            item {
                Divider(modifier = Modifier.padding(vertical = 8.dp))
            }
            item {
                SectionHeader(
                    title = "Patient follow-up",
                    subtitle = "Monitor care plans and next appointments"
                )
            }
            items(sampleFollowUps) { followUp ->
                FollowUpCard(followUp)
            }
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.End
                ) {
                    Button(onClick = {}) {
                        Text(text = "Schedule follow-up")
                    }
                }
            }
            item {
                Spacer(modifier = Modifier.height(12.dp))
            }
        }
    }
}

@Composable
fun MetricBlock(label: String, value: String) {
    Column(horizontalAlignment = Alignment.Start) {
        Text(text = value, style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
        Text(text = label, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
    }
}

@Composable
fun SectionHeader(title: String, subtitle: String) {
    Column(modifier = Modifier.fillMaxWidth()) {
        Text(text = title, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
        Text(text = subtitle, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
    }
}

@Composable
fun DemandCard(demand: Demand) {
    Card(
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(text = demand.patientName, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
                    Text(text = demand.reason, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
                StatusPill(text = demand.priority)
            }
            Spacer(modifier = Modifier.height(12.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                InfoPair(label = "Requested", value = demand.requestedDate)
                InfoPair(label = "Status", value = demand.status)
                InfoPair(label = "ID", value = demand.id)
            }
        }
    }
}

@Composable
fun FollowUpCard(followUp: FollowUp) {
    Card(
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(text = followUp.patientName, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
                    Text(text = followUp.carePlan, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
                StatusPill(text = followUp.risk)
            }
            Spacer(modifier = Modifier.height(12.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                InfoPair(label = "Last visit", value = followUp.lastVisit)
                InfoPair(label = "Next visit", value = followUp.nextVisit)
                InfoPair(label = "ID", value = followUp.id)
            }
        }
    }
}

@Composable
fun InfoPair(label: String, value: String) {
    Column(modifier = Modifier.width(96.dp)) {
        Text(text = label, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
        Text(text = value, style = MaterialTheme.typography.bodySmall, fontWeight = FontWeight.Medium)
    }
}

@Composable
fun StatusPill(text: String) {
    Surface(
        shape = RoundedCornerShape(12.dp),
        color = MaterialTheme.colorScheme.secondaryContainer
    ) {
        Row(
            modifier = Modifier
                .padding(horizontal = 12.dp, vertical = 6.dp)
                .background(MaterialTheme.colorScheme.secondaryContainer),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(text = text, style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.SemiBold)
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    ARCHAUDPATRICKTheme {
        DoctorApp()
    }
}
