package com.raktavahini.raktavahini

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
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.LocationOn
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

class EditEmergencyRequestActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)

        val documentId =
            intent.getStringExtra("documentId") ?: ""

        setContent {

            MaterialTheme {

                EditEmergencyRequestScreen(documentId)

            }
        }
    }
}

@Composable
fun EditEmergencyRequestScreen(documentId: String) {

    val context = LocalContext.current

    val db = FirebaseFirestore.getInstance()

    var bloodGroup by remember {

        mutableStateOf("")

    }

    var hospitalName by remember {

        mutableStateOf("")

    }

    var patientName by remember {

        mutableStateOf("")

    }

    var phone by remember {

        mutableStateOf("")

    }

    var district by remember {

        mutableStateOf("")

    }

    var area by remember {

        mutableStateOf("")

    }

    // LOAD FIREBASE

    LaunchedEffect(Unit) {

        db.collection("emergency_requests")

            .document(documentId)

            .get()

            .addOnSuccessListener {

                bloodGroup =
                    it.getString("bloodGroup") ?: ""

                hospitalName =
                    it.getString("hospitalName") ?: ""

                patientName =
                    it.getString("patientName") ?: ""

                phone =
                    it.getString("phone") ?: ""

                district =
                    it.getString("district") ?: ""

                area =
                    it.getString("area") ?: ""

            }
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

            // HERO CARD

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

                                text = "✏️ Edit Emergency",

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
                                    "Update or delete emergency request",

                                color =
                                    Color.White.copy(alpha = 0.9f)

                            )

                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // FORM CARD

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

                    ModernTextField(

                        value = bloodGroup,

                        onValueChange = {

                            bloodGroup = it

                        },

                        label = "Blood Group",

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

                    ModernTextField(

                        value = district,

                        onValueChange = {

                            district = it

                        },

                        label = "District",

                        icon = {
                            Icon(
                                imageVector =
                                    Icons.Default.LocationOn,
                                contentDescription = null,
                                tint = Color.White
                            )
                        }

                    )

                    Spacer(modifier = Modifier.height(18.dp))

                    // AREA

                    ModernTextField(

                        value = area,

                        onValueChange = {

                            area = it

                        },

                        label = "Area",

                        icon = {
                            Icon(
                                imageVector =
                                    Icons.Default.LocationOn,
                                contentDescription = null,
                                tint = Color.White
                            )
                        }

                    )

                    Spacer(modifier = Modifier.height(28.dp))

                    // UPDATE BUTTON

                    Button(

                        onClick = {

                            val updates = hashMapOf(

                                "bloodGroup" to bloodGroup,

                                "hospitalName" to hospitalName,

                                "patientName" to patientName,

                                "phone" to phone,

                                "district" to district,

                                "area" to area

                            )

                            db.collection("emergency_requests")

                                .document(documentId)

                                .update(updates as Map<String, Any>)

                                .addOnSuccessListener {

                                    Toast.makeText(

                                        context,

                                        "Emergency Updated",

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

                            text = "Update Emergency",

                            fontWeight =
                                FontWeight.ExtraBold,

                            fontSize = 17.sp

                        )
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    // DELETE BUTTON

                    Button(

                        onClick = {

                            db.collection("emergency_requests")

                                .document(documentId)

                                .delete()

                                .addOnSuccessListener {

                                    Toast.makeText(

                                        context,

                                        "Emergency Deleted",

                                        Toast.LENGTH_SHORT

                                    ).show()

                                }

                        },

                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color(0xFFC62828)
                        ),

                        shape = RoundedCornerShape(24.dp),

                        modifier = Modifier
                            .fillMaxWidth()
                            .height(60.dp)

                    ) {

                        Icon(

                            imageVector =
                                Icons.Default.Delete,

                            contentDescription = null

                        )

                        Spacer(
                            modifier = Modifier.width(10.dp)
                        )

                        Text(

                            text = "Delete Emergency",

                            fontWeight = FontWeight.Bold

                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(30.dp))

        }
    }
}