package com.raktavahini.raktavahini

import androidx.compose.material.icons.filled.AccountCircle
import com.google.firebase.auth.FirebaseAuth
import android.Manifest
import android.app.DatePickerDialog
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
import com.google.firebase.firestore.FirebaseFirestore
import java.util.Calendar

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)

        if (
            ContextCompat.checkSelfPermission(
                this,
                Manifest.permission.ACCESS_FINE_LOCATION
            ) != PackageManager.PERMISSION_GRANTED
        ) {

            ActivityCompat.requestPermissions(
                this,
                arrayOf(Manifest.permission.ACCESS_FINE_LOCATION),
                100
            )
        }

        setContent {

            MaterialTheme {

                MainScreen()

            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainScreen() {

    val db = FirebaseFirestore.getInstance()

    val context = LocalContext.current

    val auth = FirebaseAuth.getInstance()

    val currentUser = auth.currentUser

    val calendar = Calendar.getInstance()

    var name by remember { mutableStateOf("") }

    var age by remember { mutableStateOf("") }

    var phone by remember { mutableStateOf("") }

    var bloodGroup by remember {
        mutableStateOf("Select Blood Group")
    }

    var district by remember {
        mutableStateOf("Select District")
    }

    var area by remember {
        mutableStateOf("Select Area")
    }

    var lastDonationDate by remember {
        mutableStateOf("")
    }

    var available by remember {
        mutableStateOf(false)
    }

    var eligible by remember {
        mutableStateOf<Boolean?>(null)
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

    val areas = when (district) {

        "Mysore" -> listOf(
            "Udayagiri",
            "Rajiv Nagar",
            "NR Mohalla",
            "Vijayanagar"
        )

        "Bangalore Urban" -> listOf(
            "Whitefield",
            "Indiranagar",
            "BTM Layout"
        )

        "Mandya" -> listOf(
            "Mandya City",
            "Maddur",
            "Malavalli",
            "Srirangapatna",
            "Nagamangala"
        )

        "Hassan" -> listOf(
            "Belur",
            "Channarayapatna",
            "Sakleshpur",
            "Arsikere"
        )

        "Tumkur" -> listOf(
            "Tumkur City",
            "Tiptur",
            "Gubbi",
            "Kunigal"
        )

        else -> emptyList()
    }

    Column(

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
            )
            .verticalScroll(
                rememberScrollState()
            )
            .padding(18.dp)

    ) {

        Spacer(modifier = Modifier.height(18.dp))

        Card(

            shape = RoundedCornerShape(32.dp),

            colors = CardDefaults.cardColors(
                containerColor =
                    Color.White.copy(alpha = 0.08f)
            ),

            modifier = Modifier.fillMaxWidth()

        ) {

            Row(

                modifier = Modifier
                    .fillMaxWidth()
                    .padding(
                        horizontal = 20.dp,
                        vertical = 18.dp
                    ),

                verticalAlignment =
                    Alignment.CenterVertically

            ) {

                // PROFILE ICON

                Box(

                    modifier = Modifier
                        .size(62.dp)
                        .clip(CircleShape)
                        .background(
                            Color(0xFFFF1744).copy(alpha = 0.18f)
                        ),

                    contentAlignment = Alignment.Center

                ) {

                    Icon(

                        imageVector =
                            Icons.Default.AccountCircle,

                        contentDescription = null,

                        tint = Color(0xFFFF5252),

                        modifier = Modifier.size(40.dp)

                    )
                }

                Spacer(
                    modifier = Modifier.width(16.dp)
                )

                // USER INFO

                Column(

                    modifier = Modifier.weight(1f)

                ) {

                    Text(

                        text = "Logged In",

                        color = Color.LightGray,

                        fontSize = 13.sp

                    )

                    Spacer(
                        modifier = Modifier.height(4.dp)
                    )

                    Text(

                        text =
                            currentUser?.email
                                ?: "No Email",

                        color = Color.White,

                        fontWeight =
                            FontWeight.Bold,

                        fontSize = 16.sp

                    )
                }

                // LOGOUT BUTTON

                Button(

                    onClick = {

                        auth.signOut()

                        context.startActivity(

                            Intent(

                                context,

                                AuthActivity::class.java

                            )
                        )

                    },

                    colors = ButtonDefaults.buttonColors(
                        containerColor =
                            Color(0xFFFF1744)
                    ),

                    shape = RoundedCornerShape(18.dp),

                    contentPadding = PaddingValues(
                        horizontal = 18.dp,
                        vertical = 10.dp
                    )

                ) {

                    Text(

                        text = "Logout",

                        color = Color.White,

                        fontWeight = FontWeight.Bold

                    )
                }
            }
        }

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

                shape = RoundedCornerShape(35.dp),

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

                        Row(
                            verticalAlignment =
                                Alignment.CenterVertically
                        ) {

                            Box(

                                modifier = Modifier
                                    .size(60.dp)
                                    .clip(CircleShape)
                                    .background(
                                        Color.White.copy(alpha = 0.2f)
                                    ),

                                contentAlignment = Alignment.Center

                            ) {

                                Text(
                                    text = "🩸",
                                    fontSize = 28.sp
                                )
                            }

                            Spacer(
                                modifier = Modifier.width(16.dp)
                            )

                            Column {

                                Text(

                                    text = "RaktaVahini",

                                    color = Color.White,

                                    fontWeight =
                                        FontWeight.ExtraBold,

                                    fontSize = 32.sp

                                )

                                Text(

                                    text = "Save Lives Instantly",

                                    color = Color.White.copy(
                                        alpha = 0.9f
                                    )

                                )
                            }
                        }

                        Spacer(
                            modifier = Modifier.height(22.dp)
                        )

                        Surface(

                            shape = RoundedCornerShape(50.dp),

                            color = Color.White.copy(alpha = 0.18f)

                        ) {

                            Text(

                                text =
                                    "❤️ Every Donation Creates Hope",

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

        Spacer(modifier = Modifier.height(28.dp))

        Card(

            shape = RoundedCornerShape(32.dp),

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

                    text = "Donor Registration",

                    color = Color.White,

                    fontWeight = FontWeight.Bold,

                    fontSize = 22.sp

                )

                Spacer(modifier = Modifier.height(20.dp))

                ModernTextField(

                    value = name,

                    onValueChange = {
                        name = it
                    },

                    label = "Full Name",

                    icon = {

                        Icon(
                            imageVector = Icons.Default.Person,
                            contentDescription = null,
                            tint = Color(0xFFFF5252)
                        )
                    }
                )

                Spacer(modifier = Modifier.height(18.dp))

                ModernTextField(

                    value = age,

                    onValueChange = {

                        if (
                            it.all { char ->
                                char.isDigit()
                            } && it.length <= 3
                        ) {

                            age = it
                        }
                    },

                    label = "Age"

                )

                Spacer(modifier = Modifier.height(18.dp))

                OutlinedTextField(

                    value = phone,

                    onValueChange = {

                        if (
                            it.all { char ->
                                char.isDigit()
                            } && it.length <= 10
                        ) {

                            phone = it
                        }
                    },

                    label = {
                        Text("Phone Number")
                    },

                    placeholder = {
                        Text("Enter 10 digit number")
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

                    leadingIcon = {

                        Text(
                            text = "+91",
                            color = Color(0xFFFF5252),
                            fontWeight = FontWeight.Bold
                        )
                    },

                    shape = RoundedCornerShape(22.dp),

                    colors = modernFieldColors(),

                    modifier = Modifier.fillMaxWidth()

                )

                Spacer(modifier = Modifier.height(18.dp))

                // BLOOD GROUP

                ExposedDropdownMenuBox(

                    expanded = bloodExpanded,

                    onExpandedChange = {

                        bloodExpanded = !bloodExpanded

                    }

                ) {

                    OutlinedTextField(

                        value = bloodGroup,

                        onValueChange = {},

                        readOnly = true,

                        label = {
                            Text("Blood Group")
                        },

                        leadingIcon = {

                            Icon(
                                imageVector =
                                    Icons.Default.Favorite,
                                contentDescription = null,
                                tint = Color.Red
                            )
                        },

                        trailingIcon = {

                            ExposedDropdownMenuDefaults
                                .TrailingIcon(
                                    expanded = bloodExpanded
                                )
                        },

                        shape = RoundedCornerShape(22.dp),

                        colors = modernFieldColors(),

                        modifier = Modifier
                            .menuAnchor()
                            .fillMaxWidth()

                    )

                    ExposedDropdownMenu(

                        expanded = bloodExpanded,

                        onDismissRequest = {
                            bloodExpanded = false
                        }

                    ) {

                        bloodGroups.forEach {

                            DropdownMenuItem(

                                text = {
                                    Text(it)
                                },

                                onClick = {

                                    bloodGroup = it
                                    bloodExpanded = false

                                }
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(18.dp))

                // DISTRICT

                ExposedDropdownMenuBox(

                    expanded = districtExpanded,

                    onExpandedChange = {

                        districtExpanded =
                            !districtExpanded

                    }

                ) {

                    OutlinedTextField(

                        value = district,

                        onValueChange = {},

                        readOnly = true,

                        label = {
                            Text("District")
                        },

                        leadingIcon = {

                            Icon(
                                imageVector =
                                    Icons.Default.LocationOn,
                                contentDescription = null,
                                tint = Color(0xFFFF5252)
                            )
                        },

                        trailingIcon = {

                            ExposedDropdownMenuDefaults
                                .TrailingIcon(
                                    expanded =
                                        districtExpanded
                                )
                        },

                        shape = RoundedCornerShape(22.dp),

                        colors = modernFieldColors(),

                        modifier = Modifier
                            .menuAnchor()
                            .fillMaxWidth()

                    )

                    ExposedDropdownMenu(

                        expanded = districtExpanded,

                        onDismissRequest = {

                            districtExpanded = false

                        }

                    ) {

                        districts.forEach {

                            DropdownMenuItem(

                                text = {
                                    Text(it)
                                },

                                onClick = {

                                    district = it

                                    area = "Select Area"

                                    districtExpanded = false

                                }
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(18.dp))

                // AREA

                ExposedDropdownMenuBox(

                    expanded = areaExpanded,

                    onExpandedChange = {

                        areaExpanded = !areaExpanded

                    }

                ) {

                    OutlinedTextField(

                        value = area,

                        onValueChange = {},

                        readOnly = true,

                        label = {
                            Text("Area")
                        },

                        trailingIcon = {

                            ExposedDropdownMenuDefaults
                                .TrailingIcon(
                                    expanded = areaExpanded
                                )
                        },

                        shape = RoundedCornerShape(22.dp),

                        colors = modernFieldColors(),

                        modifier = Modifier
                            .menuAnchor()
                            .fillMaxWidth()

                    )

                    ExposedDropdownMenu(

                        expanded = areaExpanded,

                        onDismissRequest = {

                            areaExpanded = false

                        }

                    ) {

                        areas.forEach {

                            DropdownMenuItem(

                                text = {
                                    Text(it)
                                },

                                onClick = {

                                    area = it
                                    areaExpanded = false

                                }
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(22.dp))

                // DATE BUTTON

                Button(

                    onClick = {

                        DatePickerDialog(

                            context,

                            { _, year, month, day ->

                                lastDonationDate =
                                    "$day/${month + 1}/$year"

                                val selectedCalendar =
                                    Calendar.getInstance()

                                selectedCalendar.set(
                                    year,
                                    month,
                                    day
                                )

                                val today =
                                    Calendar.getInstance()

                                val diff =
                                    today.timeInMillis -
                                            selectedCalendar.timeInMillis

                                val days =
                                    diff /
                                            (1000 * 60 * 60 * 24)

                                eligible = days >= 90

                                if (eligible == true) {

                                    Toast.makeText(
                                        context,
                                        "Eligible For Donation ✅",
                                        Toast.LENGTH_LONG
                                    ).show()

                                } else {

                                    Toast.makeText(
                                        context,
                                        "Need 90 Days Gap ❌",
                                        Toast.LENGTH_LONG
                                    ).show()
                                }

                            },

                            calendar.get(Calendar.YEAR),
                            calendar.get(Calendar.MONTH),
                            calendar.get(Calendar.DAY_OF_MONTH)

                        ).show()
                    },

                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFFFF1744)
                    ),

                    shape = RoundedCornerShape(24.dp),

                    modifier = Modifier
                        .fillMaxWidth()
                        .height(62.dp)

                ) {

                    Icon(
                        imageVector = Icons.Default.DateRange,
                        contentDescription = null
                    )

                    Spacer(modifier = Modifier.width(10.dp))

                    Text(

                        if (lastDonationDate.isEmpty())
                            "Select Last Donation Date"
                        else
                            lastDonationDate,

                        fontSize = 16.sp,

                        fontWeight = FontWeight.Bold

                    )
                }

                Spacer(modifier = Modifier.height(20.dp))

                if (eligible != null) {

                    Card(

                        shape = RoundedCornerShape(24.dp),

                        colors = CardDefaults.cardColors(

                            containerColor =

                                if (eligible == true)
                                    Color(0xFF0F9D58)
                                else
                                    Color(0xFFC62828)

                        ),

                        modifier = Modifier.fillMaxWidth()

                    ) {

                        Text(

                            text =

                                if (eligible == true)
                                    "✅ Eligible For Donation"
                                else
                                    "❌ Not Eligible Yet",

                            color = Color.White,

                            modifier = Modifier.padding(18.dp),

                            fontWeight = FontWeight.Bold,

                            fontSize = 16.sp

                        )
                    }

                    Spacer(modifier = Modifier.height(20.dp))
                }
                Spacer(modifier = Modifier.height(20.dp))

                Row(

                    modifier = Modifier.fillMaxWidth(),

                    horizontalArrangement =
                        Arrangement.SpaceBetween,

                    verticalAlignment =
                        Alignment.CenterVertically

                ) {

                    Text(

                        text = "Available For Donation",

                        color = Color.White,

                        fontWeight = FontWeight.Bold,

                        fontSize = 16.sp

                    )

                    Switch(

                        checked = available,

                        onCheckedChange = {

                            available = it

                        }
                    )
                }

                Spacer(modifier = Modifier.height(28.dp))

                // REGISTER BUTTON

                Button(

                    onClick = {

                        if (

                            name.isNotEmpty() &&
                            age.isNotEmpty() &&
                            phone.length == 10 &&
                            bloodGroup !=
                            "Select Blood Group" &&
                            district !=
                            "Select District" &&
                            area != "Select Area"

                        ) {

                            val donor = hashMapOf(

                                "name" to name,
                                "age" to age,
                                "phone" to phone,
                                "bloodGroup" to bloodGroup,
                                "district" to district,
                                "area" to area,
                                "lastDonation" to
                                        lastDonationDate,
                                "available" to available,
                                "eligible" to (eligible ?: false),
                                "timestamp" to
                                        System.currentTimeMillis()

                            )

                            db.collection("donors")

                                .document(phone)

                                .set(donor)

                                .addOnSuccessListener {

                                    Toast.makeText(
                                        context,
                                        "Thank You For Saving Lives ❤️",
                                        Toast.LENGTH_SHORT
                                    ).show()

                                    // CLEAR FORM

                                    name = ""
                                    age = ""
                                    phone = ""

                                    bloodGroup =
                                        "Select Blood Group"

                                    district =
                                        "Select District"

                                    area =
                                        "Select Area"

                                    lastDonationDate = ""

                                    available = false

                                    eligible = false

                                    bloodExpanded = false
                                    districtExpanded = false
                                    areaExpanded = false
                                }

                                .addOnFailureListener {

                                    Toast.makeText(
                                        context,
                                        "Failed To Register",
                                        Toast.LENGTH_SHORT
                                    ).show()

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

                        text = "Register Donor",

                        fontWeight = FontWeight.ExtraBold,

                        fontSize = 18.sp

                    )
                }

                Spacer(modifier = Modifier.height(18.dp))

                // VIEW DONORS BUTTON

                Button(

                    onClick = {

                        context.startActivity(

                            Intent(
                                context,
                                DonorListActivity::class.java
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

                        text = "View Donors",

                        fontWeight = FontWeight.Bold,

                        color = Color.White,

                        fontSize = 16.sp

                    )
                }

                Spacer(modifier = Modifier.height(16.dp))

                // EMERGENCY BUTTON

                Button(

                    onClick = {

                        context.startActivity(

                            Intent(
                                context,
                                EmergencyRequestActivity::class.java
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

                        text = "Emergency Blood Request",

                        fontWeight = FontWeight.Bold,

                        color = Color.White,

                        fontSize = 16.sp

                    )
                }

                Spacer(modifier = Modifier.height(20.dp))
            }
        }
    }
}

@Composable
fun ModernTextField(

    value: String,

    onValueChange: (String) -> Unit,

    label: String,

    icon: @Composable (() -> Unit)? = null

) {

    OutlinedTextField(

        value = value,

        onValueChange = onValueChange,

        label = {
            Text(label)
        },

        leadingIcon = icon,

        shape = RoundedCornerShape(22.dp),

        colors = modernFieldColors(),

        modifier = Modifier.fillMaxWidth()

    )
}

@Composable
fun modernFieldColors() = OutlinedTextFieldDefaults.colors(

    focusedContainerColor =
        Color.White.copy(alpha = 0.06f),

    unfocusedContainerColor =
        Color.White.copy(alpha = 0.04f),

    focusedBorderColor = Color(0xFFFF5252),

    unfocusedBorderColor = Color.Gray,

    focusedTextColor = Color.White,

    unfocusedTextColor = Color.White,

    focusedLabelColor = Color(0xFFFF5252),

    unfocusedLabelColor = Color.LightGray,

    cursorColor = Color(0xFFFF5252)

)