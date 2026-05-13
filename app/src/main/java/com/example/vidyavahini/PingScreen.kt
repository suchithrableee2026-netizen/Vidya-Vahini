package com.example.vidyavahini

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.BookmarkBorder
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController

@Composable
fun PingScreen(
    routeName: String,
    navController: NavHostController
) {

    val context = LocalContext.current

    // ROUTE DETAILS
    val stopDetails =
        when {

            routeName.contains("RV") -> Triple(
                "Mysore Road → Kengeri → RVCE",
                "Kengeri",
                "8 mins"
            )

            routeName.contains("BMS") -> Triple(
                "Basavanagudi → Lalbagh → BMSCE",
                "Lalbagh",
                "6 mins"
            )

            routeName.contains("PES") -> Triple(
                "Banashankari → Uttarahalli → PES",
                "Uttarahalli",
                "10 mins"
            )

            routeName.contains("REVA") -> Triple(
                "Hebbal → Yelahanka → REVA",
                "Yelahanka",
                "12 mins"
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

    val recentPings = listOf(

        Triple(
            "8:32 AM",
            "Bus just crossed $currentStop",
            "Ramesh"
        ),

        Triple(
            "8:17 AM",
            "Bus at $currentStop",
            "Sita"
        ),

        Triple(
            "8:05 AM",
            "Bus left starting point",
            "Mahesh"
        )
    )

    Scaffold(

        containerColor = Color.White,

        bottomBar = {

            NavigationBar {

                NavigationBarItem(
                    selected = false,
                    onClick = {
                        navController.navigate("routes")
                    },
                    icon = { Text("🏠") },
                    label = { Text("Home") }
                )

                NavigationBarItem(
                    selected = false,
                    onClick = {
                        navController.navigate("map/$routeName")
                    },
                    icon = { Text("📍") },
                    label = { Text("Map") }
                )

                NavigationBarItem(
                    selected = true,
                    onClick = { },
                    icon = { Text("📡") },
                    label = { Text("Ping") }
                )

                NavigationBarItem(
                    selected = false,
                    onClick = {
                        navController.navigate("report/$routeName")
                    },
                    icon = { Text("🔔") },
                    label = { Text("Alerts") }
                )

                NavigationBarItem(
                    selected = false,
                    onClick = {
                        navController.navigate("profile")
                    },
                    icon = { Text("👤") },
                    label = { Text("Profile") }
                )
            }
        }

    ) { padding ->

        Column(

            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(18.dp)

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

                Column(
                    horizontalAlignment =
                        Alignment.CenterHorizontally
                ) {

                    Text(
                        text = currentStop,
                        fontSize = 28.sp,
                        fontWeight = FontWeight.Bold
                    )

                    Text(
                        text = "On $routeName",
                        color = Color.Gray,
                        fontSize = 15.sp
                    )
                }

                IconButton(
                    onClick = { }
                ) {

                    Icon(
                        Icons.Default.BookmarkBorder,
                        contentDescription = null
                    )
                }
            }

            Spacer(
                modifier = Modifier.height(20.dp)
            )

            // LAST PING CARD
            Card(

                modifier = Modifier
                    .fillMaxWidth(),

                shape = RoundedCornerShape(24.dp),

                colors = CardDefaults.cardColors(
                    containerColor =
                        Color(0xFFE9F8D8)
                )
            ) {

                Column(

                    modifier = Modifier
                        .padding(20.dp)

                ) {

                    Row(

                        modifier = Modifier
                            .fillMaxWidth(),

                        horizontalArrangement =
                            Arrangement.SpaceBetween
                    ) {

                        Text(
                            text = "Last Ping",
                            fontSize = 28.sp,
                            fontWeight = FontWeight.Bold
                        )

                        Text(
                            text = "✅",
                            fontSize = 28.sp
                        )
                    }

                    Spacer(
                        modifier = Modifier.height(16.dp)
                    )

                    Row(

                        verticalAlignment =
                            Alignment.Top

                    ) {

                        Text(
                            text = "8:32 AM",
                            fontSize = 18.sp,
                            color = Color.Gray
                        )

                        Spacer(
                            modifier = Modifier.width(20.dp)
                        )

                        Column {

                            Text(
                                text =
                                    "Bus just crossed\n$currentStop",

                                fontSize = 28.sp,

                                fontWeight = FontWeight.Bold
                            )

                            Spacer(
                                modifier = Modifier.height(20.dp)
                            )

                            Row(
                                verticalAlignment =
                                    Alignment.CenterVertically
                            ) {

                                Text(
                                    text = "👨",
                                    fontSize = 42.sp
                                )

                                Spacer(
                                    modifier = Modifier.width(10.dp)
                                )

                                Text(
                                    text = "Posted by Ramesh",
                                    fontSize = 22.sp
                                )
                            }
                        }
                    }
                }
            }

            Spacer(
                modifier = Modifier.height(30.dp)
            )

            // ETA
            Text(
                text = "Estimated Time of Arrival",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(
                modifier = Modifier.height(10.dp)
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

                    fontSize = 80.sp,

                    fontWeight = FontWeight.Bold
                )

                Spacer(
                    modifier = Modifier.width(10.dp)
                )

                Text(
                    text = "mins",
                    fontSize = 28.sp
                )
            }

            Text(
                text =
                    "Expected at your stop around 8:45 AM",

                color = Color.Gray,

                fontSize = 18.sp
            )

            Spacer(
                modifier = Modifier.height(25.dp)
            )

            Divider()

            Spacer(
                modifier = Modifier.height(20.dp)
            )

            // AVG TIME
            Text(
                text = "Average Time to Next Stop",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(
                modifier = Modifier.height(10.dp)
            )

            Text(
                text = etaTime,
                fontSize = 40.sp,
                fontWeight = FontWeight.Bold
            )

            Text(
                text = "(Based on past 7 days)",
                color = Color.Gray,
                fontSize = 16.sp
            )

            Spacer(
                modifier = Modifier.height(25.dp)
            )

            Divider()

            Spacer(
                modifier = Modifier.height(20.dp)
            )

            // RECENT PINGS
            Text(
                text = "Recent Pings",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(
                modifier = Modifier.height(20.dp)
            )

            recentPings.forEach { ping ->

                Row(

                    modifier = Modifier
                        .fillMaxWidth(),

                    horizontalArrangement =
                        Arrangement.SpaceBetween

                ) {

                    Text(
                        text = ping.first,
                        fontSize = 18.sp
                    )

                    Text(
                        text = ping.second,
                        fontSize = 18.sp
                    )

                    Text(
                        text = ping.third,
                        fontSize = 18.sp
                    )
                }

                Spacer(
                    modifier = Modifier.height(18.dp)
                )
            }

            Spacer(
                modifier = Modifier.height(30.dp)
            )

            // PING BUTTON
            Button(

                onClick = {

                    Toast.makeText(

                        context,

                        "Bus at next stop • ETA $etaTime",

                        Toast.LENGTH_LONG

                    ).show()
                },

                modifier = Modifier
                    .fillMaxWidth()
                    .height(65.dp),

                shape = RoundedCornerShape(20.dp),

                colors = ButtonDefaults.buttonColors(
                    containerColor =
                        Color(0xFF00C853)
                )
            ) {

                Text(
                    text = "📡 Ping: Bus at Next Stop",
                    fontSize = 24.sp
                )
            }
        }
    }
}