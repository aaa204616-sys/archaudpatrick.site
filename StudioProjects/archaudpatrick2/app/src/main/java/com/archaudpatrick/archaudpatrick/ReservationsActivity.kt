package com.archaudpatrick.archaudpatrick

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.archaudpatrick.archaudpatrick.ui.theme.ArchaudpatrickTheme

class ReservationsActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ArchaudpatrickTheme {
                ReservationsScreen()
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun ReservationsScreen() {
    val patients = remember { mutableStateListOf<Patient>() }
    val reservations = remember { mutableStateListOf<Reservation>() }
    var nextPatientId by remember { mutableIntStateOf(1) }
    var nextReservationId by remember { mutableIntStateOf(1) }
    var newPatientName by remember { mutableStateOf("") }
    var selectedPatientId by remember { mutableIntStateOf(0) }
    var selectedPatientName by remember { mutableStateOf("") }
    var date by remember { mutableStateOf("") }
    var time by remember { mutableStateOf("") }
    var reason by remember { mutableStateOf("") }
    var menuExpanded by remember { mutableStateOf(false) }

    if (patients.isNotEmpty() && selectedPatientId == 0) {
        selectedPatientId = patients.first().id
        selectedPatientName = patients.first().name
    }

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = { TopAppBar(title = { Text("Reservations") }) }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Card(modifier = Modifier.fillMaxWidth()) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Text("Patient list", style = MaterialTheme.typography.titleMedium)
                    OutlinedTextField(
                        value = newPatientName,
                        onValueChange = { newPatientName = it },
                        label = { Text("New patient name") },
                        modifier = Modifier.fillMaxWidth()
                    )
                    Button(
                        onClick = {
                            if (newPatientName.isNotBlank()) {
                                patients.add(
                                    Patient(
                                        id = nextPatientId++,
                                        name = newPatientName.trim()
                                    )
                                )
                                selectedPatientId = patients.last().id
                                selectedPatientName = patients.last().name
                                newPatientName = ""
                            }
                        },
                        enabled = newPatientName.isNotBlank()
                    ) {
                        Text("Add patient")
                    }
                }
            }

            Card(modifier = Modifier.fillMaxWidth()) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Text("Create reservation", style = MaterialTheme.typography.titleMedium)

                    Button(
                        onClick = { menuExpanded = true },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(selectedPatientName.ifBlank { "Select patient" })
                    }
                    DropdownMenu(
                        expanded = menuExpanded,
                        onDismissRequest = { menuExpanded = false }
                    ) {
                        patients.forEach { patient ->
                            DropdownMenuItem(
                                text = { Text(patient.name) },
                                onClick = {
                                    selectedPatientId = patient.id
                                    selectedPatientName = patient.name
                                    menuExpanded = false
                                }
                            )
                        }
                    }

                    OutlinedTextField(
                        value = date,
                        onValueChange = { date = it },
                        label = { Text("Date (YYYY-MM-DD)") },
                        modifier = Modifier.fillMaxWidth()
                    )
                    OutlinedTextField(
                        value = time,
                        onValueChange = { time = it },
                        label = { Text("Time (HH:MM)") },
                        modifier = Modifier.fillMaxWidth()
                    )
                    OutlinedTextField(
                        value = reason,
                        onValueChange = { reason = it },
                        label = { Text("Reason") },
                        modifier = Modifier.fillMaxWidth()
                    )
                    Button(
                        onClick = {
                            if (selectedPatientId != 0 && date.isNotBlank() && time.isNotBlank()) {
                                reservations.add(
                                    Reservation(
                                        id = nextReservationId++,
                                        patientId = selectedPatientId,
                                        date = date.trim(),
                                        time = time.trim(),
                                        reason = reason.trim(),
                                        status = "Scheduled"
                                    )
                                )
                                date = ""
                                time = ""
                                reason = ""
                            }
                        },
                        enabled = selectedPatientId != 0 && date.isNotBlank() && time.isNotBlank()
                    ) {
                        Text("Add reservation")
                    }
                }
            }

            if (reservations.isEmpty()) {
                Text("No reservations yet.", style = MaterialTheme.typography.bodySmall)
            } else {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    reservations.forEach { reservation ->
                        ReservationRow(
                            reservation = reservation,
                            patientName = patients.firstOrNull { it.id == reservation.patientId }?.name
                                ?: "Unknown"
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun ReservationRow(reservation: Reservation, patientName: String) {
    Card(modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(12.dp)) {
            Text(
                "$patientName - ${reservation.date} ${reservation.time}",
                style = MaterialTheme.typography.titleSmall
            )
            if (reservation.reason.isNotBlank()) {
                Text("Reason: ${reservation.reason}")
            }
            Text("Status: ${reservation.status}")
        }
    }
}

