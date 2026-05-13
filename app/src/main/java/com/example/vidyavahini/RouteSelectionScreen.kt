package com.example.vidyavahini

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController

@Composable
fun RouteSelectionScreen(
    navController: NavHostController
) {

    var searchText by remember {

        mutableStateOf("")
    }

    val routes = listOf(

        Triple(
            "RV College Route",
            "Mysore Road → Kengeri → RVCE",
            "120 students"
        ),

        Triple(
            "BMS College Route",
            "Basavanagudi → Lalbagh → BMSCE",
            "95 students"
        ),

        Triple(
            "MS Ramaiah Route",
            "Yeshwanthpur → Mathikere → MSRIT",
            "110 students"
        ),

        Triple(
            "PES University Route",
            "Banashankari → Uttarahalli → PES",
            "85 students"
        ),

        Triple(
            "Dayananda Sagar Route",
            "JP Nagar → Banashankari → DSCE",
            "100 students"
        ),

        Triple(
            "Jain University Route",
            "Jayanagar → Kanakapura Road → Jain",
            "75 students"
        ),

        Triple(
            "Christ University Route",
            "BTM → Dairy Circle → Christ",
            "130 students"
        ),

        Triple(
            "New Horizon Route",
            "Marathahalli → Bellandur → NHCE",
            "90 students"
        ),

        Triple(
            "CMR University Route",
            "HRBR Layout → Hennur → CMR",
            "70 students"
        ),

        Triple(
            "REVA University Route",
            "Hebbal → Yelahanka → REVA",
            "105 students"
        )
    )

    val filteredRoutes =

        routes.filter {

            it.first.contains(
                searchText,
                ignoreCase = true
            )
        }

    Scaffold(

        bottomBar = {

            NavigationBar(

                containerColor = Color.White
            ) {

                NavigationBarItem(
                    selected = true,
                    onClick = {},
                    icon = {
                        Text("🏠")
                    },
                    label = {
                        Text("Home")
                    }
                )

                NavigationBarItem(
                    selected = false,
                    onClick = {},
                    icon = {
                        Text("🗺")
                    },
                    label = {
                        Text("Map")
                    }
                )

                NavigationBarItem(
                    selected = false,
                    onClick = {},
                    icon = {

                        Box(
                            modifier = Modifier
                                .size(55.dp)
                                .background(
                                    Color(0xFF0E8F4D),
                                    CircleShape
                                ),

                            contentAlignment =
                                Alignment.Center
                        ) {

                            Text(
                                text = "📡",
                                color = Color.White
                            )
                        }
                    },
                    label = {
                        Text("Ping")
                    }
                )

                NavigationBarItem(
                    selected = false,
                    onClick = {},
                    icon = {
                        Text("🔔")
                    },
                    label = {
                        Text("Alerts")
                    }
                )

                NavigationBarItem(
                    selected = false,
                    onClick = {},
                    icon = {
                        Text("👤")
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
                .padding(padding)
                .padding(16.dp)
        ) {

            // TOP BAR
            Row(
                modifier = Modifier.fillMaxWidth(),

                horizontalArrangement =
                    Arrangement.SpaceBetween,

                verticalAlignment =
                    Alignment.CenterVertically
            ) {

                Text(
                    text = "Select Your Route",

                    fontSize = 32.sp,

                    fontWeight = FontWeight.Bold
                )

                Icon(
                    Icons.Default.Notifications,
                    contentDescription = null
                )
            }

            Spacer(
                modifier =
                    Modifier.height(8.dp)
            )

            Text(
                text =
                    "Choose your college/school route",

                color = Color.Gray
            )

            Spacer(
                modifier =
                    Modifier.height(20.dp)
            )

            // SEARCH BAR
            OutlinedTextField(

                value = searchText,

                onValueChange = {

                    searchText = it
                },

                modifier =
                    Modifier.fillMaxWidth(),

                placeholder = {

                    Text(
                        "Search route or location..."
                    )
                },

                leadingIcon = {

                    Icon(
                        Icons.Default.Search,
                        contentDescription = null
                    )
                },

                shape =
                    RoundedCornerShape(16.dp)
            )

            Spacer(
                modifier =
                    Modifier.height(20.dp)
            )

            Text(
                text = "Your Recent Routes",

                fontWeight = FontWeight.Bold,

                fontSize = 20.sp
            )

            Spacer(
                modifier =
                    Modifier.height(16.dp)
            )

            // ROUTE LIST
            LazyColumn {

                items(filteredRoutes) { route ->

                    RouteCard(

                        title = route.first,

                        subtitle = route.second,

                        students = route.third,

                        onClick = {

                            navController.navigate(
                                "dashboard/${route.first}"
                            )
                        }
                    )

                    Spacer(
                        modifier =
                            Modifier.height(14.dp)
                    )
                }
            }
        }
    }
}

@Composable
fun RouteCard(
    title: String,
    subtitle: String,
    students: String,
    onClick: () -> Unit
) {

    Card(

        modifier = Modifier
            .fillMaxWidth()
            .clickable {

                onClick()
            },

        shape =
            RoundedCornerShape(20.dp),

        colors =
            CardDefaults.cardColors(
                containerColor = Color.White
            ),

        elevation =
            CardDefaults.cardElevation(
                defaultElevation = 4.dp
            )
    ) {

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(18.dp),

            verticalAlignment =
                Alignment.CenterVertically
        ) {

            // LOCATION ICON
            Box(
                modifier = Modifier
                    .size(50.dp)
                    .background(
                        Color(0xFFE8F5E9),
                        CircleShape
                    ),

                contentAlignment =
                    Alignment.Center
            ) {

                Icon(
                    Icons.Default.LocationOn,
                    contentDescription = null,

                    tint = Color(0xFF0E8F4D)
                )
            }

            Spacer(
                modifier =
                    Modifier.width(16.dp)
            )

            Column(
                modifier = Modifier.weight(1f)
            ) {

                Text(
                    text = title,

                    fontWeight = FontWeight.Bold,

                    fontSize = 18.sp
                )

                Spacer(
                    modifier =
                        Modifier.height(4.dp)
                )

                Text(
                    text = subtitle,

                    color = Color.Gray
                )

                Spacer(
                    modifier =
                        Modifier.height(4.dp)
                )

                Text(
                    text = students,

                    color = Color.Gray,

                    fontSize = 13.sp
                )
            }

            // ACTIVE BUTTON
            Box(
                modifier = Modifier
                    .background(
                        Color(0xFFE8F5E9),
                        RoundedCornerShape(12.dp)
                    )
                    .padding(
                        horizontal = 12.dp,
                        vertical = 6.dp
                    )
            ) {

                Text(
                    text = "Active",

                    color = Color(0xFF0E8F4D)
                )
            }
        }
    }
}