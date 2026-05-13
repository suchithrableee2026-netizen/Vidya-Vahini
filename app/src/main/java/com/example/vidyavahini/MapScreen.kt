package com.example.vidyavahini

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Place
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.google.android.gms.maps.CameraUpdateFactory
import com.google.android.gms.maps.model.CameraPosition
import com.google.android.gms.maps.model.LatLng
import com.google.maps.android.compose.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MapScreen(
    routeName: String,
    navController: NavHostController
) {

    val routes = mapOf(

        "RV College Route" to listOf(
            Pair("Mysore Road", LatLng(12.9141, 77.5200)),
            Pair("Kengeri", LatLng(12.9081, 77.4850)),
            Pair("RVCE", LatLng(12.9237, 77.4987))
        ),

        "BMS College Route" to listOf(
            Pair("Basavanagudi", LatLng(12.9416, 77.5736)),
            Pair("Lalbagh", LatLng(12.9507, 77.5848)),
            Pair("BMSCE", LatLng(12.9400, 77.5653))
        ),

        "PES University Route" to listOf(
            Pair("Banashankari", LatLng(12.9255, 77.5468)),
            Pair("Uttarahalli", LatLng(12.9147, 77.5456)),
            Pair("PES University", LatLng(12.9348, 77.5371))
        ),

        "REVA University Route" to listOf(
            Pair("Hebbal", LatLng(13.0358, 77.5970)),
            Pair("Yelahanka", LatLng(13.1007, 77.5963)),
            Pair("REVA University", LatLng(13.1165, 77.6347))
        )
    )

    var expanded by remember {
        mutableStateOf(false)
    }

    var selectedRoute by remember {
        mutableStateOf(routeName)
    }

    val stops = routes[selectedRoute] ?: emptyList()

    val cameraPositionState =
        rememberCameraPositionState {

            position = CameraPosition.fromLatLngZoom(
                stops.firstOrNull()?.second
                    ?: LatLng(12.9716, 77.5946),
                11f
            )
        }

    Scaffold(

        bottomBar = {

            NavigationBar(

                containerColor = Color(0xFF11182B)

            ) {

                // HOME
                NavigationBarItem(

                    selected = false,

                    onClick = {

                        navController.navigate(
                            "routes"
                        ) {

                            popUpTo("routes") {
                                inclusive = false
                            }

                            launchSingleTop = true
                        }
                    },

                    icon = {

                        Icon(
                            Icons.Default.Home,
                            contentDescription = null,
                            tint = Color.White
                        )
                    },

                    label = {

                        Text(
                            text = "Home",
                            color = Color.White
                        )
                    }
                )

                // MAP
                NavigationBarItem(

                    selected = true,

                    onClick = {

                        navController.navigate(
                            "map/$selectedRoute"
                        ) {

                            popUpTo(
                                "map/$selectedRoute"
                            ) {
                                inclusive = false
                            }

                            launchSingleTop = true
                        }
                    },

                    icon = {

                        Icon(
                            Icons.Default.LocationOn,
                            contentDescription = null,
                            tint = Color(0xFF00C853)
                        )
                    },

                    label = {

                        Text(
                            text = "Map",
                            color = Color.White
                        )
                    }
                )

                // PING
                NavigationBarItem(

                    selected = false,

                    onClick = {

                        navController.navigate(
                            "ping/$selectedRoute"
                        ) {

                            launchSingleTop = true
                        }
                    },

                    icon = {

                        Icon(
                            Icons.Default.Place,
                            contentDescription = null,
                            tint = Color.White
                        )
                    },

                    label = {

                        Text(
                            text = "Ping",
                            color = Color.White
                        )
                    }
                )

                // ALERTS
                NavigationBarItem(

                    selected = false,

                    onClick = {

                        navController.navigate(
                            "report/$selectedRoute"
                        ) {

                            launchSingleTop = true
                        }
                    },

                    icon = {

                        Icon(
                            Icons.Default.Notifications,
                            contentDescription = null,
                            tint = Color.White
                        )
                    },

                    label = {

                        Text(
                            text = "Alerts",
                            color = Color.White
                        )
                    }
                )

                // PROFILE
                NavigationBarItem(

                    selected = false,

                    onClick = {

                        navController.navigate(
                            "profile"
                        ) {

                            launchSingleTop = true
                        }
                    },

                    icon = {

                        Icon(
                            Icons.Default.AccountCircle,
                            contentDescription = null,
                            tint = Color.White
                        )
                    },

                    label = {

                        Text(
                            text = "Profile",
                            color = Color.White
                        )
                    }
                )
            }
        }

    ) { padding ->

        Column(

            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .background(Color(0xFFF5F7F2))
                .padding(16.dp)

        ) {

            Text(
                text = selectedRoute,
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(10.dp))

            // SELECT LOCATION
            ExposedDropdownMenuBox(

                expanded = expanded,

                onExpandedChange = {
                    expanded = !expanded
                }

            ) {

                TextField(

                    value = selectedRoute,

                    onValueChange = {},

                    readOnly = true,

                    label = {
                        Text("Select Location")
                    },

                    trailingIcon = {

                        ExposedDropdownMenuDefaults
                            .TrailingIcon(
                                expanded = expanded
                            )
                    },

                    modifier = Modifier
                        .menuAnchor()
                        .fillMaxWidth()
                )

                ExposedDropdownMenu(

                    expanded = expanded,

                    onDismissRequest = {
                        expanded = false
                    }

                ) {

                    routes.keys.forEach { route ->

                        DropdownMenuItem(

                            text = {
                                Text(route)
                            },

                            onClick = {

                                selectedRoute = route

                                expanded = false

                                cameraPositionState.move(
                                    CameraUpdateFactory.newLatLngZoom(
                                        routes[route]!![0].second,
                                        11f
                                    )
                                )
                            }
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(18.dp))

            // GOOGLE MAP
            GoogleMap(

                modifier = Modifier
                    .fillMaxWidth()
                    .height(450.dp)
                    .clip(RoundedCornerShape(24.dp)),

                cameraPositionState =
                    cameraPositionState

            ) {

                stops.forEachIndexed { index, stop ->

                    Marker(

                        state = MarkerState(
                            position = stop.second
                        ),

                        title = stop.first,

                        snippet =
                            if (index == 1)
                                "🚌 Bus crossed ${stop.first}"
                            else
                                stop.first
                    )
                }

                Polyline(

                    points = stops.map { it.second },

                    color = Color(0xFF00C853),

                    width = 16f
                )
            }

            Spacer(modifier = Modifier.height(20.dp))

            // BUS STOPS
            Row(

                modifier = Modifier.fillMaxWidth(),

                horizontalArrangement =
                    Arrangement.SpaceEvenly

            ) {

                stops.forEachIndexed { index, stop ->

                    Column(
                        horizontalAlignment =
                            Alignment.CenterHorizontally
                    ) {

                        Box(

                            modifier = Modifier
                                .size(65.dp)
                                .clip(CircleShape)
                                .background(
                                    Color(0xFF00C853)
                                ),

                            contentAlignment =
                                Alignment.Center

                        ) {

                            Text(

                                text =
                                    if (index == 1)
                                        "🚌"
                                    else
                                        "📍",

                                fontSize = 26.sp
                            )
                        }

                        Spacer(
                            modifier = Modifier.height(8.dp)
                        )

                        Text(
                            text = stop.first,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
        }
    }
}