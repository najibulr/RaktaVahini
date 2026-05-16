package com.raktavahini.raktavahini

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.slideInVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.google.firebase.firestore.FirebaseFirestore

class EmergencyRequestActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)

        setContent {

            MaterialTheme {

                EmergencyRequestScreen()

            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EmergencyRequestScreen() {

    val db = FirebaseFirestore.getInstance()

    val context = LocalContext.current

    val bloodGroups = listOf(

        "A+",
        "A-",
        "B+",
        "B-",
        "AB+",
        "AB-",
        "O+",
        "O-"

    )

    val districts = listOf(

        "Mysore",
        "Bangalore Urban",
        "Mandya",
        "Hassan",
        "Tumkur"

    )

    var bloodGroup by remember {

        mutableStateOf("Select Blood Group")

    }

    var hospitalName by remember {

        mutableStateOf("")

    }

    var patientName by remember {

        mutableStateOf("")

    }

    var age by remember {

        mutableStateOf("")

    }

    var phone by remember {

        mutableStateOf("")

    }

    var district by remember {

        mutableStateOf("Select District")

    }

    var area by remember {

        mutableStateOf("Select Area")

    }

    var bloodExpanded by remember {

        mutableStateOf(false)

    }

    var districtExpanded by remember {

        mutableStateOf(false)

    }

    var areaExpanded by remember {

        mutableStateOf(false)

    }

    val areas = when (district) {

        "Mysore" -> listOf(
            "Vijayanagar",
            "Kuvempunagar",
            "Hebbal",
            "N R Mohalla",
            "Rajiv Nagar",
            "Udayagiri"
        )

        "Bangalore Urban" -> listOf(
            "Whitefield",
            "Indiranagar",
            "BTM Layout",
            "Marathahalli"
        )

        "Mandya" -> listOf(
            "Maddur",
            "Malavalli",
            "Nagamangala"
        )

        "Hassan" -> listOf(
            "Belur",
            "Arsikere",
            "Sakleshpur"
        )

        "Tumkur" -> listOf(
            "Tiptur",
            "Gubbi",
            "Kunigal"
        )

        else -> emptyList()
    }

    LazyColumn(

        modifier = Modifier
            .fillMaxSize()
            .background(

                brush = Brush.verticalGradient(

                    colors = listOf(
                        Color(0xFF0F172A),
                        Color(0xFF111827),
                        Color(0xFF1E293B)
                    )
                )
            ),

        contentPadding = PaddingValues(18.dp)

    ) {

        item {

            Spacer(modifier = Modifier.height(12.dp))

            AnimatedVisibility(

                visible = true,

                enter =
                    fadeIn(
                        animationSpec = tween(1000)
                    ) +
                            slideInVertically(
                                initialOffsetY = { -200 },
                                animationSpec = tween(1000)
                            )

            ) {

                Card(

                    shape = RoundedCornerShape(34.dp),

                    colors = CardDefaults.cardColors(
                        containerColor = Color.Transparent
                    ),

                    modifier = Modifier.fillMaxWidth()

                ) {

                    Box(

                        modifier = Modifier
                            .background(

                                brush = Brush.linearGradient(

                                    colors = listOf(
                                        Color(0xFFFF1744),
                                        Color(0xFFFF5252),
                                        Color(0xFFFF8A80)
                                    )
                                )
                            )
                            .padding(28.dp)

                    ) {

                        Column {

                            Text(

                                text = "🚨 Emergency Request",

                                color = Color.White,

                                fontWeight =
                                    FontWeight.ExtraBold,

                                fontSize = 30.sp

                            )

                            Spacer(
                                modifier = Modifier.height(10.dp)
                            )

                            Text(

                                text =
                                    "Request blood instantly",

                                color =
                                    Color.White.copy(alpha = 0.9f)

                            )

                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            Card(

                shape = RoundedCornerShape(30.dp),

                colors = CardDefaults.cardColors(
                    containerColor =
                        Color.White.copy(alpha = 0.08f)
                ),

                modifier = Modifier.fillMaxWidth()

            ) {

                Column(

                    modifier = Modifier.padding(20.dp)

                ) {

                    // BLOOD GROUP

                    ModernDropdown(

                        value = bloodGroup,

                        label = "Blood Group Needed",

                        expanded = bloodExpanded,

                        onExpand = {

                            bloodExpanded = !bloodExpanded

                        },

                        onDismiss = {

                            bloodExpanded = false

                        },

                        items = bloodGroups,

                        onSelect = {

                            bloodGroup = it
                            bloodExpanded = false

                        }

                    )

                    Spacer(modifier = Modifier.height(18.dp))

                    // HOSPITAL

                    ModernTextField(

                        value = hospitalName,

                        onValueChange = {

                            hospitalName = it

                        },

                        label = "Hospital Name",

                        icon = {
                            Icon(
                                imageVector =
                                    Icons.Default.Favorite,
                                contentDescription = null,
                                tint = Color.Red
                            )
                        }

                    )

                    Spacer(modifier = Modifier.height(18.dp))

                    // PATIENT

                    ModernTextField(

                        value = patientName,

                        onValueChange = {

                            patientName = it

                        },

                        label = "Patient Name",

                        icon = {
                            Icon(
                                imageVector =
                                    Icons.Default.Person,
                                contentDescription = null,
                                tint = Color.White
                            )
                        }

                    )

                    Spacer(modifier = Modifier.height(18.dp))

                    // AGE

                    OutlinedTextField(

                        value = age,

                        onValueChange = {

                            if (
                                it.all { char ->
                                    char.isDigit()
                                } &&
                                it.length <= 3
                            ) {

                                age = it

                            }
                        },

                        label = {

                            Text("Age")

                        },

                        keyboardOptions =
                            KeyboardOptions(
                                keyboardType =
                                    KeyboardType.Number
                            ),

                        shape = RoundedCornerShape(22.dp),

                        colors = modernFieldColors(),

                        modifier = Modifier.fillMaxWidth()

                    )

                    Spacer(modifier = Modifier.height(18.dp))

                    // PHONE

                    OutlinedTextField(

                        value = phone,

                        onValueChange = {

                            if (
                                it.all { char ->
                                    char.isDigit()
                                } &&
                                it.length <= 10
                            ) {

                                phone = it

                            }
                        },

                        label = {

                            Text("Phone Number")

                        },

                        supportingText = {

                            when {

                                phone.isEmpty() -> {

                                    Text(
                                        "Mobile number required",
                                        color = Color.LightGray
                                    )
                                }

                                phone.length < 10 -> {

                                    Text(
                                        "Enter complete 10 digits",
                                        color = Color.Yellow
                                    )
                                }

                                else -> {

                                    Text(
                                        "Valid mobile number ✅",
                                        color = Color.Green
                                    )
                                }
                            }
                        },

                        keyboardOptions =
                            KeyboardOptions(
                                keyboardType =
                                    KeyboardType.Number
                            ),

                        shape = RoundedCornerShape(22.dp),

                        colors = modernFieldColors(),

                        modifier = Modifier.fillMaxWidth()

                    )

                    Spacer(modifier = Modifier.height(18.dp))

                    // DISTRICT

                    ModernDropdown(

                        value = district,

                        label = "District",

                        expanded = districtExpanded,

                        onExpand = {

                            districtExpanded =
                                !districtExpanded

                        },

                        onDismiss = {

                            districtExpanded = false

                        },

                        items = districts,

                        onSelect = {

                            district = it
                            area = "Select Area"
                            districtExpanded = false

                        }

                    )

                    Spacer(modifier = Modifier.height(18.dp))

                    // AREA

                    ModernDropdown(

                        value = area,

                        label = "Area",

                        expanded = areaExpanded,

                        onExpand = {

                            areaExpanded = !areaExpanded

                        },

                        onDismiss = {

                            areaExpanded = false

                        },

                        items = areas,

                        onSelect = {

                            area = it
                            areaExpanded = false

                        }

                    )

                    Spacer(modifier = Modifier.height(28.dp))

                    // SUBMIT BUTTON

                    Button(

                        onClick = {

                            if (

                                bloodGroup !=
                                "Select Blood Group" &&

                                hospitalName.isNotEmpty() &&

                                patientName.isNotEmpty() &&

                                age.isNotEmpty() &&

                                phone.length == 10 &&

                                district !=
                                "Select District" &&

                                area != "Select Area"

                            ) {

                                val request = hashMapOf(

                                    "bloodGroup" to bloodGroup,
                                    "hospitalName" to hospitalName,
                                    "patientName" to patientName,
                                    "age" to age,
                                    "phone" to phone,
                                    "district" to district,
                                    "area" to area,

                                    "timestamp" to
                                            System.currentTimeMillis()

                                )

                                db.collection(
                                    "emergency_requests"
                                )

                                    .add(request)

                                    .addOnSuccessListener {

                                        Toast.makeText(

                                            context,

                                            "Emergency Request Submitted",

                                            Toast.LENGTH_SHORT

                                        ).show()

                                        bloodGroup =
                                            "Select Blood Group"

                                        hospitalName = ""
                                        patientName = ""
                                        age = ""
                                        phone = ""
                                        district =
                                            "Select District"

                                        area = "Select Area"

                                    }

                            } else {

                                Toast.makeText(

                                    context,

                                    "Please Fill All Details",

                                    Toast.LENGTH_SHORT

                                ).show()

                            }
                        },

                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color(0xFFFF1744)
                        ),

                        shape = RoundedCornerShape(24.dp),

                        modifier = Modifier
                            .fillMaxWidth()
                            .height(64.dp)

                    ) {

                        Text(

                            text =
                                "Submit Emergency Request",

                            fontWeight =
                                FontWeight.ExtraBold,

                            fontSize = 17.sp

                        )
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    // UPDATED VIEW BUTTON

                    Button(

                        onClick = {

                            context.startActivity(

                                Intent(

                                    context,

                                    EmergencyRequestListActivity::class.java

                                )
                            )
                        },

                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color(0xFFFF1744)
                        ),

                        shape = RoundedCornerShape(24.dp),

                        modifier = Modifier
                            .fillMaxWidth()
                            .height(60.dp)

                    ) {

                        Text(

                            text =
                                "View Emergency Requests",

                            fontWeight = FontWeight.Bold,

                            color = Color.White,

                            fontSize = 16.sp

                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(30.dp))

        }
    }
}