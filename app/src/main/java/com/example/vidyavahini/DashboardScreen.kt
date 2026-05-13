package com.example.vidyavahini

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Place
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import java.text.SimpleDateFormat
import java.util.*

@Composable
fun DashboardScreen(

    routeName: String,

    navController: NavHostController

) {

    val context = LocalContext.current

    val currentTime = SimpleDateFormat(
        "hh:mm a",
        Locale.getDefault()
    ).format(Date())

    // ROUTE DETAILS
    val stopDetails =
        when {

            routeName.contains("RV") -> Triple(
                "Mysore Road → Kengeri → RVCE",
                "Kengeri",
                "12 mins"
            )

            routeName.contains("BMS") -> Triple(
                "Basavanagudi → Lalbagh → BMSCE",
                "Lalbagh",
                "10 mins"
            )

            routeName.contains("PES") -> Triple(
                "Banashankari → Uttarahalli → PES",
                "Uttarahalli",
                "8 mins"
            )

            routeName.contains("REVA") -> Triple(
                "Hebbal → Yelahanka → REVA",
                "Yelahanka",
                "15 mins"
            )

            else -> Triple(
                "BTM → Dairy Circle → Christ",
                "Dairy Circle",
                "7 mins"
            )
        }

    val routeStops = stopDetails.first
    val currentStop = stopDetails.second
    val etaTime = stopDetails.third

    val firstStop =
        routeStops.split("→")[0].trim()

    val middleStop =
        routeStops.split("→")[1].trim()

    val lastStop =
        routeStops.split("→")[2].trim()

    Scaffold(

        containerColor = Color(0xFFF4FFF5),

        bottomBar = {

            NavigationBar(

                containerColor = Color.White

            ) {

                // HOME
                NavigationBarItem(

                    selected = true,

                    onClick = { },

                    icon = {

                        Icon(
                            Icons.Default.Home,
                            contentDescription = null,
                            tint = Color(0xFF00B248)
                        )
                    },

                    label = {
                        Text("Home")
                    }
                )

                // MAP
                NavigationBarItem(

                    selected = false,

                    onClick = {

                        navController.navigate(
                            "map/$routeName"
                        )
                    },

                    icon = {

                        Icon(
                            Icons.Default.LocationOn,
                            contentDescription = null
                        )
                    },

                    label = {
                        Text("Map")
                    }
                )

                // PING
                NavigationBarItem(

                    selected = false,

                    onClick = {

                        navController.navigate(
                            "ping/$routeName"
                        )
                    },

                    icon = {

                        Icon(
                            Icons.Default.Place,
                            contentDescription = null
                        )
                    },

                    label = {
                        Text("Ping")
                    }
                )

                // ALERTS
                NavigationBarItem(

                    selected = false,

                    onClick = {

                        navController.navigate(
                            "report"
                        )
                    },

                    icon = {

                        Icon(
                            Icons.Default.Notifications,
                            contentDescription = null
                        )
                    },

                    label = {
                        Text("Alerts")
                    }
                )

                // PROFILE
                NavigationBarItem(

                    selected = false,

                    onClick = {

                        navController.navigate(
                            "profile"
                        )
                    },

                    icon = {

                        Icon(
                            Icons.Default.AccountCircle,
                            contentDescription = null
                        )
                    },

                    label = {
                        Text("Profile")
                    }
                )
            }
        }

    ) { padding ->

        Column(

            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(
                    rememberScrollState()
                )
                .background(Color(0xFFF4FFF5))
                .padding(padding)
                .padding(16.dp)

        ) {

            // TOP BAR
            Row(

                modifier = Modifier
                    .fillMaxWidth(),

                horizontalArrangement =
                    Arrangement.SpaceBetween,

                verticalAlignment =
                    Alignment.CenterVertically

            ) {

                Row(

                    verticalAlignment =
                        Alignment.CenterVertically

                ) {

                    IconButton(

                        onClick = {

                            navController.popBackStack()
                        }

                    ) {

                        Icon(
                            Icons.Default.ArrowBack,
                            contentDescription = null
                        )
                    }

                    Spacer(
                        modifier = Modifier.width(6.dp)
                    )

                    Text(

                        text = routeName,

                        fontSize = 30.sp,

                        fontWeight = FontWeight.Bold
                    )
                }

                Text(
                    text = "🔔",
                    fontSize = 32.sp
                )
            }

            Spacer(
                modifier = Modifier.height(20.dp)
            )

            // BUS STATUS CARD
            Card(

                modifier = Modifier
                    .fillMaxWidth(),

                shape = RoundedCornerShape(28.dp),

                colors = CardDefaults.cardColors(
                    containerColor =
                        Color(0xFF00B248)
                )

            ) {

                Column(

                    modifier = Modifier
                        .padding(22.dp)

                ) {

                    Row(

                        modifier = Modifier
                            .fillMaxWidth(),

                        horizontalArrangement =
                            Arrangement.SpaceBetween

                    ) {

                        Text(

                            text = "Bus Status",

                            color = Color.White,

                            fontSize = 20.sp
                        )

                        Card(

                            shape =
                                RoundedCornerShape(12.dp)

                        ) {

                            Text(

                                text = "📍 Live",

                                modifier = Modifier
                                    .padding(
                                        horizontal = 14.dp,
                                        vertical = 8.dp
                                    ),

                                fontSize = 16.sp
                            )
                        }
                    }

                    Spacer(
                        modifier = Modifier.height(18.dp)
                    )

                    Text(

                        text =
                            "Bus just crossed\n$currentStop",

                        color = Color.White,

                        fontWeight = FontWeight.Bold,

                        fontSize = 34.sp
                    )

                    Spacer(
                        modifier = Modifier.height(10.dp)
                    )

                    Text(

                        text = "at $currentTime",

                        color = Color.White,

                        fontSize = 22.sp
                    )
                }
            }

            Spacer(
                modifier = Modifier.height(26.dp)
            )

            // ETA
            Text(

                text = "Estimated Time of Arrival",

                fontSize = 24.sp,

                fontWeight = FontWeight.Bold
            )

            Spacer(
                modifier = Modifier.height(12.dp)
            )

            Row(

                verticalAlignment =
                    Alignment.Bottom

            ) {

                Text(

                    text =
                        etaTime.replace(
                            " mins",
                            ""
                        ),

                    fontSize = 90.sp,

                    fontWeight = FontWeight.Bold
                )

                Spacer(
                    modifier = Modifier.width(8.dp)
                )

                Text(

                    text = "mins",

                    fontSize = 28.sp
                )
            }

            Text(

                text =
                    "Expected at your stop around $currentTime",

                fontSize = 18.sp,

                color = Color.Gray
            )

            Spacer(
                modifier = Modifier.height(30.dp)
            )

            // BUS STOP LINE
            Column(

                modifier = Modifier
                    .fillMaxWidth()

            ) {

                Box(

                    modifier = Modifier
                        .fillMaxWidth()
                        .height(85.dp)

                ) {

                    Row(

                        modifier = Modifier
                            .padding(top = 32.dp)
                            .fillMaxWidth(),

                        verticalAlignment =
                            Alignment.CenterVertically

                    ) {

                        // FIRST DOT
                        Box(
                            modifier = Modifier
                                .size(20.dp)
                                .background(
                                    Color(0xFF00B248),
                                    CircleShape
                                )
                        )

                        // GREEN LINE
                        Box(
                            modifier = Modifier
                                .weight(1f)
                                .height(5.dp)
                                .background(
                                    Color(0xFF00B248)
                                )
                        )

                        // CURRENT DOT
                        Box(
                            modifier = Modifier
                                .size(20.dp)
                                .background(
                                    Color(0xFF00B248),
                                    CircleShape
                                )
                        )

                        // GRAY LINE
                        Box(
                            modifier = Modifier
                                .weight(1f)
                                .height(5.dp)
                                .background(
                                    Color.LightGray
                                )
                        )

                        // LAST DOT
                        Box(
                            modifier = Modifier
                                .size(20.dp)
                                .background(
                                    Color.LightGray,
                                    CircleShape
                                )
                        )
                    }

                    // BUS ICON
                    Text(

                        text = "🚌",

                        fontSize = 30.sp,

                        modifier = Modifier
                            .align(Alignment.TopCenter)
                    )
                }

                Spacer(
                    modifier = Modifier.height(8.dp)
                )

                Row(

                    modifier = Modifier
                        .fillMaxWidth(),

                    horizontalArrangement =
                        Arrangement.SpaceBetween

                ) {

                    Text(
                        text = firstStop,
                        fontSize = 18.sp
                    )

                    Text(
                        text = middleStop,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold
                    )

                    Text(
                        text = lastStop,
                        fontSize = 18.sp
                    )
                }
            }

            Spacer(
                modifier = Modifier.height(30.dp)
            )

            // PING BUTTON
            Button(

                onClick = {

                    Toast.makeText(

                        context,

                        "🚌 Next Stop Address:\n$middleStop\nETA: $etaTime",

                        Toast.LENGTH_LONG

                    ).show()
                },

                modifier = Modifier
                    .fillMaxWidth()
                    .height(62.dp),

                shape = RoundedCornerShape(18.dp),

                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF00A651)
                )

            ) {

                Row(

                    modifier = Modifier.fillMaxWidth(),

                    horizontalArrangement =
                        Arrangement.Center,

                    verticalAlignment =
                        Alignment.CenterVertically

                ) {

                    Text(
                        text = "📶",
                        fontSize = 22.sp
                    )

                    Spacer(
                        modifier = Modifier.width(10.dp)
                    )

                    Text(

                        text = "Ping: Bus at Next Stop",

                        color = Color.White,

                        fontSize = 20.sp,

                        fontWeight = FontWeight.SemiBold
                    )
                }
            }

            Spacer(
                modifier = Modifier.height(16.dp)
            )

            // I REACHED BUTTON
            Button(

                onClick = {

                    Toast.makeText(

                        context,

                        "🎓 Reached College Successfully\nArrival Time: $currentTime\nHave a Nice Day 😊",

                        Toast.LENGTH_LONG

                    ).show()
                },

                modifier = Modifier
                    .fillMaxWidth()
                    .height(62.dp),

                shape = RoundedCornerShape(18.dp),

                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFFEFFFF1)
                )

            ) {

                Row(

                    modifier = Modifier.fillMaxWidth(),

                    horizontalArrangement =
                        Arrangement.Center,

                    verticalAlignment =
                        Alignment.CenterVertically

                ) {

                    Text(
                        text = "🛡️",
                        fontSize = 22.sp
                    )

                    Spacer(
                        modifier = Modifier.width(10.dp)
                    )

                    Text(

                        text = "I Reached College",

                        color = Color.Black,

                        fontSize = 20.sp,

                        fontWeight = FontWeight.Medium
                    )
                }
            }

            Spacer(
                modifier = Modifier.height(30.dp)
            )
        }
    }
}