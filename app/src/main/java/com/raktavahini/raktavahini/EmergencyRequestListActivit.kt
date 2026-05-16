package com.raktavahini.raktavahini

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.slideInVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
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
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.google.firebase.firestore.FirebaseFirestore

class EmergencyRequestListActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)

        setContent {

            MaterialTheme {

                EmergencyRequestListScreen()

            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EmergencyRequestListScreen() {

    val db = FirebaseFirestore.getInstance()

    var requestList by remember {

        mutableStateOf(listOf<EmergencyRequest>())

    }

    // FILTER STATES

    var selectedBlood by remember {

        mutableStateOf("All Blood Groups")

    }

    var selectedDistrict by remember {

        mutableStateOf("All Districts")

    }

    var selectedArea by remember {

        mutableStateOf("All Areas")

    }

    // DROPDOWNS

    var bloodExpanded by remember {

        mutableStateOf(false)

    }

    var districtExpanded by remember {

        mutableStateOf(false)

    }

    var areaExpanded by remember {

        mutableStateOf(false)

    }

    // BLOOD GROUPS

    val bloodGroups = listOf(

        "All Blood Groups",
        "A+",
        "A-",
        "B+",
        "B-",
        "AB+",
        "AB-",
        "O+",
        "O-"

    )

    // DISTRICTS

    val districts = listOf(

        "All Districts",
        "Mysore",
        "Bangalore Urban",
        "Mandya",
        "Hassan",
        "Tumkur"

    )

    // AREA FILTERS

    val areas = when (selectedDistrict) {

        "Mysore" -> listOf(
            "All Areas",
            "Vijayanagar",
            "Kuvempunagar",
            "Hebbal"
        )

        "Bangalore Urban" -> listOf(
            "All Areas",
            "Whitefield",
            "Indiranagar",
            "BTM Layout"
        )

        "Mandya" -> listOf(
            "All Areas",
            "Maddur",
            "Malavalli"
        )

        "Hassan" -> listOf(
            "All Areas",
            "Belur",
            "Arsikere"
        )

        else -> listOf("All Areas")
    }

    // FIREBASE REALTIME

    LaunchedEffect(Unit) {

        db.collection("emergency_requests")

            .addSnapshotListener { value, error ->

                if (error != null) {

                    return@addSnapshotListener

                }

                if (value != null) {

                    requestList = value.documents.map {

                        EmergencyRequest(

                            documentId = it.id,

                            bloodGroup =
                                it.getString("bloodGroup") ?: "",

                            hospitalName =
                                it.getString("hospitalName") ?: "",

                            patientName =
                                it.getString("patientName") ?: "",

                            phone =
                                it.getString("phone") ?: "",

                            district =
                                it.getString("district") ?: "",

                            area =
                                it.getString("area") ?: ""

                        )
                    }.reversed()
                }
            }
    }

    // FILTER LOGIC

    val filteredList = requestList.filter { request ->

        val bloodMatch =

            selectedBlood == "All Blood Groups" ||

                    request.bloodGroup.equals(
                        selectedBlood,
                        true
                    )

        val districtMatch =

            selectedDistrict == "All Districts" ||

                    request.district.equals(
                        selectedDistrict,
                        true
                    )

        val areaMatch =

            selectedArea == "All Areas" ||

                    request.area.equals(
                        selectedArea,
                        true
                    )

        bloodMatch &&
                districtMatch &&
                areaMatch
    }

    // MAIN UI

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

        // TOP SECTION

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

                                text = "🚨 Emergency Requests",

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
                                    "Find blood instantly and save lives",

                                color =
                                    Color.White.copy(alpha = 0.9f)

                            )

                            Spacer(
                                modifier = Modifier.height(18.dp)
                            )

                            Surface(

                                shape = RoundedCornerShape(50.dp),

                                color =
                                    Color.White.copy(alpha = 0.18f)

                            ) {

                                Text(

                                    text =
                                        "🩸 Total Requests: ${filteredList.size}",

                                    color = Color.White,

                                    modifier = Modifier.padding(
                                        horizontal = 18.dp,
                                        vertical = 10.dp
                                    )
                                )
                            }
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // FILTER CARD

            Card(

                shape = RoundedCornerShape(30.dp),

                colors = CardDefaults.cardColors(
                    containerColor =
                        Color.White.copy(alpha = 0.08f)
                ),

                modifier = Modifier.fillMaxWidth()

            ) {

                Column(

                    modifier = Modifier.padding(18.dp)

                ) {

                    ModernDropdown(

                        value = selectedBlood,

                        label = "Blood Group",

                        expanded = bloodExpanded,

                        onExpand = {

                            bloodExpanded = !bloodExpanded

                        },

                        onDismiss = {

                            bloodExpanded = false

                        },

                        items = bloodGroups,

                        onSelect = {

                            selectedBlood = it
                            bloodExpanded = false

                        }

                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    ModernDropdown(

                        value = selectedDistrict,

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

                            selectedDistrict = it
                            selectedArea = "All Areas"
                            districtExpanded = false

                        }

                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    ModernDropdown(

                        value = selectedArea,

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

                            selectedArea = it
                            areaExpanded = false

                        }

                    )

                }
            }

            Spacer(modifier = Modifier.height(20.dp))

        }

        // EMPTY UI

        if (filteredList.isEmpty()) {

            item {

                Box(

                    modifier = Modifier
                        .fillParentMaxSize(),

                    contentAlignment = Alignment.Center

                ) {

                    Text(

                        text = "No Emergency Requests Found",

                        color = Color.White,

                        fontSize = 18.sp

                    )
                }
            }

        } else {

            // REQUEST LIST

            items(filteredList) { request ->

                EmergencyCardModern(request)

                Spacer(
                    modifier = Modifier.height(16.dp)
                )

            }
        }
    }
}

@Composable
fun EmergencyCardModern(request: EmergencyRequest) {

    val context = LocalContext.current

    Card(

        shape = RoundedCornerShape(28.dp),

        colors = CardDefaults.cardColors(
            containerColor =
                Color.White.copy(alpha = 0.08f)
        ),

        modifier = Modifier.fillMaxWidth()

    ) {

        Column(

            modifier = Modifier.padding(20.dp)

        ) {

            Text(

                text = request.bloodGroup,

                color = Color.Red,

                fontWeight = FontWeight.ExtraBold,

                fontSize = 30.sp

            )

            Spacer(modifier = Modifier.height(14.dp))

            EmergencyInfoRow(

                icon = {

                    Icon(

                        imageVector = Icons.Default.Favorite,

                        contentDescription = null,

                        tint = Color.White

                    )
                },

                text = request.hospitalName

            )

            EmergencyInfoRow(

                icon = {

                    Icon(

                        imageVector = Icons.Default.Person,

                        contentDescription = null,

                        tint = Color.White

                    )
                },

                text = request.patientName

            )

            EmergencyInfoRow(

                icon = {

                    Icon(

                        imageVector = Icons.Default.LocationOn,

                        contentDescription = null,

                        tint = Color.White

                    )
                },

                text =
                    "${request.district}, ${request.area}"

            )

            Spacer(modifier = Modifier.height(20.dp))

            Row(

                horizontalArrangement =
                    Arrangement.spacedBy(12.dp)

            ) {

                Button(

                    onClick = {

                        val intent = Intent(

                            Intent.ACTION_DIAL,

                            Uri.parse(
                                "tel:${request.phone}"
                            )

                        )

                        context.startActivity(intent)

                    },

                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFF0F9D58)
                    ),

                    shape = RoundedCornerShape(18.dp)

                ) {

                    Text("Call")

                }

                Button(

                    onClick = {

                        val intent = Intent(

                            Intent.ACTION_VIEW,

                            Uri.parse(
                                "sms:${request.phone}"
                            )

                        )

                        context.startActivity(intent)

                    },

                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFF1E88E5)
                    ),

                    shape = RoundedCornerShape(18.dp)

                ) {

                    Text("Message")

                }

                Button(

                    onClick = {

                        val intent = Intent(

                            context,
                            EditEmergencyRequestActivity::class.java

                        )

                        intent.putExtra(
                            "documentId",
                            request.documentId
                        )

                        context.startActivity(intent)

                    },

                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFFFF6F00)
                    ),

                    shape = RoundedCornerShape(18.dp)

                ) {

                    Text("Edit")

                }
            }
        }
    }
}

@Composable
fun EmergencyInfoRow(

    icon: @Composable () -> Unit,

    text: String

) {

    Row(

        verticalAlignment =
            Alignment.CenterVertically,

        modifier = Modifier.padding(vertical = 6.dp)

    ) {

        icon()

        Spacer(modifier = Modifier.width(10.dp))

        Text(

            text = text,

            color = Color.White

        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ModernDropdown(

    value: String,

    label: String,

    expanded: Boolean,

    onExpand: () -> Unit,

    onDismiss: () -> Unit,

    items: List<String>,

    onSelect: (String) -> Unit

) {

    ExposedDropdownMenuBox(

        expanded = expanded,

        onExpandedChange = {

            onExpand()

        }

    ) {

        OutlinedTextField(

            value = value,

            onValueChange = {},

            readOnly = true,

            label = {

                Text(label)

            },

            trailingIcon = {

                ExposedDropdownMenuDefaults.TrailingIcon(
                    expanded = expanded
                )

            },

            shape = RoundedCornerShape(22.dp),

            colors = OutlinedTextFieldDefaults.colors(

                focusedContainerColor =
                    Color.White.copy(alpha = 0.06f),

                unfocusedContainerColor =
                    Color.White.copy(alpha = 0.04f),

                focusedBorderColor =
                    Color(0xFFFF5252),

                unfocusedBorderColor =
                    Color.Gray,

                focusedTextColor = Color.White,

                unfocusedTextColor = Color.White,

                focusedLabelColor =
                    Color(0xFFFF5252),

                unfocusedLabelColor =
                    Color.LightGray

            ),

            modifier = Modifier
                .menuAnchor()
                .fillMaxWidth()

        )

        ExposedDropdownMenu(

            expanded = expanded,

            onDismissRequest = {

                onDismiss()

            }

        ) {

            items.forEach {

                DropdownMenuItem(

                    text = {

                        Text(it)

                    },

                    onClick = {

                        onSelect(it)

                    }

                )
            }
        }
    }
}