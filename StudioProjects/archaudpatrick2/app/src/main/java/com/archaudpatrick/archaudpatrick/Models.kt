package com.archaudpatrick.archaudpatrick

data class Patient(
    val id: Int,
    val name: String,
    val phone: String = "",
    val notes: String = ""
)

data class Reservation(
    val id: Int,
    val patientId: Int,
    val date: String,
    val time: String,
    val reason: String,
    val status: String
)
