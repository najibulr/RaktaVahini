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
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.google.firebase.firestore.FirebaseFirestore

class EditDonorActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)

        val documentId =
            intent.getStringExtra("documentId") ?: ""

        setContent {

            MaterialTheme {

                EditDonorScreen(documentId)

            }
        }
    }
}

@Composable
fun EditDonorScreen(documentId: String) {

    val context = LocalContext.current

    val db = FirebaseFirestore.getInstance()

    var name by remember { mutableStateOf("") }

    var age by remember { mutableStateOf("") }

    var phone by remember { mutableStateOf("") }

    var bloodGroup by remember { mutableStateOf("") }

    var district by remember { mutableStateOf("") }

    var area by remember { mutableStateOf("") }

    var lastDonation by remember { mutableStateOf("") }

    var available by remember { mutableStateOf(false) }

    // LOAD FIREBASE DATA

    LaunchedEffect(Unit) {

        db.collection("donors")

            .document(documentId)

            .get()

            .addOnSuccessListener {

                name =
                    it.getString("name") ?: ""

                age =
                    it.getString("age") ?: ""

                phone =
                    it.getString("phone") ?: ""

                bloodGroup =
                    it.getString("bloodGroup") ?: ""

                district =
                    it.getString("district") ?: ""

                area =
                    it.getString("area") ?: ""

                lastDonation =
                    it.getString("lastDonation") ?: ""

                available =
                    it.getBoolean("available") ?: false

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

                                text = "🩸 Edit Donor",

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
                                    "Update donor information",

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

                    // NAME

                    ModernTextField(

                        value = name,

                        onValueChange = {

                            name = it

                        },

                        label = "Full Name",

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

                    Spacer(modifier = Modifier.height(18.dp))

                    // LAST DONATION

                    ModernTextField(

                        value = lastDonation,

                        onValueChange = {

                            lastDonation = it

                        },

                        label = "Last Donation Date",

                        icon = {
                            Icon(
                                imageVector =
                                    Icons.Default.DateRange,
                                contentDescription = null,
                                tint = Color.White
                            )
                        }

                    )

                    Spacer(modifier = Modifier.height(20.dp))

                    // AVAILABLE SWITCH

                    Row(

                        modifier = Modifier.fillMaxWidth(),

                        horizontalArrangement =
                            Arrangement.SpaceBetween,

                        verticalAlignment =
                            Alignment.CenterVertically

                    ) {

                        Text(

                            text =
                                "Available For Donation",

                            color = Color.White,

                            fontWeight =
                                FontWeight.Bold

                        )

                        Switch(

                            checked = available,

                            onCheckedChange = {

                                available = it

                            }
                        )
                    }

                    Spacer(modifier = Modifier.height(28.dp))

                    // UPDATE BUTTON

                    Button(

                        onClick = {

                            val updates = hashMapOf(

                                "name" to name,

                                "age" to age,

                                "phone" to phone,

                                "bloodGroup" to bloodGroup,

                                "district" to district,

                                "area" to area,

                                "lastDonation" to
                                        lastDonation,

                                "available" to available

                            )

                            db.collection("donors")

                                .document(documentId)

                                .update(updates as Map<String, Any>)

                                .addOnSuccessListener {

                                    Toast.makeText(

                                        context,

                                        "Donor Updated",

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

                            text = "Update Donor",

                            fontWeight =
                                FontWeight.ExtraBold,

                            fontSize = 17.sp

                        )
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    // DELETE BUTTON

                    Button(

                        onClick = {

                            db.collection("donors")

                                .document(documentId)

                                .delete()

                                .addOnSuccessListener {

                                    Toast.makeText(

                                        context,

                                        "Donor Deleted",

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

                            text = "Delete Donor",

                            fontWeight = FontWeight.Bold

                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(30.dp))

        }
    }
}