package com.raktavahini.raktavahini

data class EmergencyRequest(

    val documentId: String = "",

    val bloodGroup: String = "",

    val hospitalName: String = "",

    val patientName: String = "",

    val age: String = "",

    val phone: String = "",

    val district: String = "",

    val area: String = "",

    val timestamp: Long = 0L

)