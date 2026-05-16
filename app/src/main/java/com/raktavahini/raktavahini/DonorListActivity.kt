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
import androidx.compose.material.icons.filled.DateRange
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
import java.text.SimpleDateFormat
import java.util.*
import java.util.concurrent.TimeUnit

data class Donor(

    val documentId: String = "",

    val name: String = "",
    val age: String = "",
    val phone: String = "",
    val bloodGroup: String = "",
    val state: String = "",
    val district: String = "",
    val area: String = "",
    val lastDonation: String = "",
    val available: Boolean = false,
    val eligible: Boolean = false,
    val timestamp: Long = 0

)

class DonorListActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)

        setContent {

            MaterialTheme {

                DonorListScreen()

            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DonorListScreen() {

    val db = FirebaseFirestore.getInstance()

    var donorList by remember {

        mutableStateOf(listOf<Donor>())

    }

    var bloodSearch by remember {

        mutableStateOf("")

    }

    var districtSearch by remember {

        mutableStateOf("")

    }

    var areaSearch by remember {

        mutableStateOf("")

    }

    var districtExpanded by remember {

        mutableStateOf(false)

    }

    var areaExpanded by remember {

        mutableStateOf(false)

    }

    val districts = listOf(

        "All",
        "Mysore",
        "Mandya",
        "Bangalore Urban",
        "Hassan",
        "Tumkur"

    )

    val areas = when (districtSearch) {

        "Mysore" -> listOf(
            "All",
            "Udayagiri",
            "Hebbal",
            "Vijayanagar",
            "Kuvempunagar",
            "Rajiv Nagar"
        )

        "Mandya" -> listOf(
            "All",
            "Maddur",
            "Malavalli",
            "Nagamangala"
        )

        "Bangalore Urban" -> listOf(
            "All",
            "Whitefield",
            "Indiranagar",
            "BTM Layout",
            "Marathahalli"
        )

        "Hassan" -> listOf(
            "All",
            "Belur",
            "Arsikere",
            "Sakleshpur"
        )

        "Tumkur" -> listOf(
            "All",
            "Tiptur",
            "Gubbi",
            "Kunigal"
        )

        else -> listOf("All")
    }

    // FIREBASE REALTIME

    LaunchedEffect(Unit) {

        db.collection("donors")

            .addSnapshotListener { value, error ->

                if (error != null) {

                    return@addSnapshotListener

                }

                if (value != null) {

                    donorList = value.documents.map {

                        Donor(

                            documentId = it.id,

                            name =
                                it.getString("name") ?: "",

                            age =
                                it.getString("age") ?: "",

                            phone =
                                it.getString("phone") ?: "",

                            bloodGroup =
                                it.getString("bloodGroup") ?: "",

                            state =
                                it.getString("state") ?: "",

                            district =
                                it.getString("district") ?: "",

                            area =
                                it.getString("area") ?: "",

                            lastDonation =
                                it.getString("lastDonation") ?: "",

                            available =
                                it.getBoolean("available") ?: false,

                            eligible =
                                it.getBoolean("eligible") ?: false,

                            timestamp =
                                it.getLong("timestamp") ?: 0

                        )

                    }.sortedByDescending {

                        it.timestamp

                    }

                }
            }
    }

    val filteredList = donorList.filter {

        it.bloodGroup.contains(
            bloodSearch,
            ignoreCase = true
        )

                &&

                it.district.contains(
                    districtSearch,
                    ignoreCase = true
                )

                &&

                it.area.contains(
                    areaSearch,
                    ignoreCase = true
                )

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

                                text = "🩸 Blood Donors",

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
                                    "Find blood donors instantly",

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
                                        "👥 Total Donors: ${filteredList.size}",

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

                    ModernTextField(

                        value = bloodSearch,

                        onValueChange = {

                            bloodSearch = it

                        },

                        label = "Search Blood Group",

                        icon = {
                            Icon(
                                imageVector =
                                    Icons.Default.Favorite,
                                contentDescription = null,
                                tint = Color.Red
                            )
                        }

                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    // DISTRICT

                    ModernDropdown(

                        value =
                            if (districtSearch.isEmpty())
                                "All"
                            else districtSearch,

                        label = "Search District",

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

                            districtSearch =
                                if (it == "All")
                                    ""
                                else
                                    it

                            areaSearch = ""

                            districtExpanded = false

                        }

                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    // AREA

                    ModernDropdown(

                        value =
                            if (areaSearch.isEmpty())
                                "All"
                            else areaSearch,

                        label = "Search Area",

                        expanded = areaExpanded,

                        onExpand = {

                            areaExpanded =
                                !areaExpanded

                        },

                        onDismiss = {

                            areaExpanded = false

                        },

                        items = areas,

                        onSelect = {

                            areaSearch =
                                if (it == "All")
                                    ""
                                else
                                    it

                            areaExpanded = false

                        }

                    )

                }
            }

            Spacer(modifier = Modifier.height(22.dp))

        }

        // DONOR LIST

        items(filteredList) { donor ->

            DonorCardModern(donor)

            Spacer(
                modifier = Modifier.height(18.dp)
            )

        }

    }
}

@Composable
fun DonorCardModern(donor: Donor) {

    val context = LocalContext.current

    val eligible = isEligible(donor.lastDonation)

    val bothTrue =
        donor.available && eligible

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

            Text(

                text = donor.name,

                color = Color.White,

                fontWeight = FontWeight.ExtraBold,

                fontSize = 28.sp

            )

            Spacer(modifier = Modifier.height(16.dp))

            DonorInfoRow(

                icon = {
                    Icon(
                        imageVector =
                            Icons.Default.Favorite,
                        contentDescription = null,
                        tint = Color.Red
                    )
                },

                text =
                    "Blood Group: ${donor.bloodGroup}"

            )

            DonorInfoRow(

                icon = {
                    Icon(
                        imageVector =
                            Icons.Default.Person,
                        contentDescription = null,
                        tint = Color.White
                    )
                },

                text = "Age: ${donor.age}"

            )

            DonorInfoRow(

                icon = {
                    Icon(
                        imageVector =
                            Icons.Default.LocationOn,
                        contentDescription = null,
                        tint = Color.White
                    )
                },

                text =
                    "${donor.district}, ${donor.area}"

            )

            DonorInfoRow(

                icon = {
                    Icon(
                        imageVector =
                            Icons.Default.DateRange,
                        contentDescription = null,
                        tint = Color.White
                    )
                },

                text =
                    "Last Donation: ${donor.lastDonation}"

            )

            Spacer(modifier = Modifier.height(14.dp))

            Text(

                text =
                    if (bothTrue)
                        "✅ Available & Eligible"
                    else
                        "❌ Not Available",

                color =
                    if (bothTrue)
                        Color(0xFF00E676)
                    else
                        Color.Red,

                fontWeight = FontWeight.Bold

            )

            Spacer(modifier = Modifier.height(20.dp))

            Row(

                horizontalArrangement =
                    Arrangement.spacedBy(12.dp)

            ) {

                // CALL

                Button(

                    onClick = {

                        val intent = Intent(

                            Intent.ACTION_DIAL,

                            Uri.parse(
                                "tel:${donor.phone}"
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

                // MESSAGE

                Button(

                    onClick = {

                        val intent = Intent(

                            Intent.ACTION_VIEW,

                            Uri.parse(
                                "sms:${donor.phone}"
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

                // EDIT

                Button(

                    onClick = {

                        val intent = Intent(

                            context,
                            EditDonorActivity::class.java

                        )

                        intent.putExtra(
                            "documentId",
                            donor.documentId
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
fun DonorInfoRow(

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

fun isEligible(date: String): Boolean {

    return try {

        val sdf = SimpleDateFormat(

            "d/M/yyyy",

            Locale.getDefault()

        )

        val lastDate = sdf.parse(date)

        val today = Date()

        val diff =
            today.time - lastDate.time

        val days =
            TimeUnit.MILLISECONDS.toDays(diff)

        days >= 90

    }

    catch (e: Exception) {

        false

    }

}