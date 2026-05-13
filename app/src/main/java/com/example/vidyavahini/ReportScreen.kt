package com.example.vidyavahini

import android.widget.Toast
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.google.firebase.database.FirebaseDatabase

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ReportScreen(
    navController: NavHostController,
    routeName: String
) {

    val context = LocalContext.current

    var selectedIssue by remember {

        mutableStateOf("")
    }

    Scaffold(

        topBar = {

            TopAppBar(

                title = {

                    Text(
                        text = "Report Breakdown"
                    )
                },

                navigationIcon = {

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
                }
            )
        }
    ) { padding ->

        Column(

            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(20.dp)
        ) {

            Text(
                text =
                    "Help others by reporting any issues",

                fontSize = 24.sp,

                fontWeight = FontWeight.Bold
            )

            Spacer(
                modifier =
                    Modifier.height(24.dp)
            )

            // BUS BREAKDOWN
            ReportItem(

                title = "🚌 Bus Breakdown",

                description =
                    "Bus stopped due to fault",

                onClick = {

                    selectedIssue =
                        "Bus Breakdown"
                }
            )

            // HEAVY DELAY
            ReportItem(

                title = "⏰ Heavy Delay",

                description =
                    "Bus delayed more than 20 mins",

                onClick = {

                    selectedIssue =
                        "Heavy Delay"
                }
            )

            // ROAD BLOCK
            ReportItem(

                title = "🚧 Road Block",

                description =
                    "Traffic or road blocked",

                onClick = {

                    selectedIssue =
                        "Road Block"
                }
            )

            // OTHER ISSUE
            ReportItem(

                title = "⚠ Other Issue",

                description =
                    "Any other problem",

                onClick = {

                    selectedIssue =
                        "Other Issue"
                }
            )

            Spacer(
                modifier =
                    Modifier.height(24.dp)
            )

            Text(
                text =
                    "Selected: $selectedIssue",

                fontWeight = FontWeight.Bold
            )

            Spacer(
                modifier =
                    Modifier.height(24.dp)
            )

            // SUBMIT BUTTON
            Button(

                onClick = {

                    if (selectedIssue.isNotEmpty()) {

                        val database =
                            FirebaseDatabase
                                .getInstance()
                                .getReference(
                                    "Reports"
                                )

                        val reportId =
                            database.push().key

                        val reportData = mapOf(

                            "issue" to
                                    selectedIssue,

                            "time" to
                                    System.currentTimeMillis()
                        )

                        if (reportId != null) {

                            database
                                .child(reportId)
                                .setValue(reportData)
                        }

                        Toast.makeText(

                            context,

                            "Report Submitted",

                            Toast.LENGTH_SHORT
                        ).show()
                    }
                    else {

                        Toast.makeText(

                            context,

                            "Select Issue First",

                            Toast.LENGTH_SHORT
                        ).show()
                    }
                },

                modifier =
                    Modifier.fillMaxWidth(),

                colors =
                    ButtonDefaults.buttonColors(
                        containerColor =
                            Color(0xFF0E8F4D)
                    ),

                shape =
                    RoundedCornerShape(18.dp)
            ) {

                Text(
                    text = "Submit Report"
                )
            }
        }
    }
}

@Composable
fun ReportItem(

    title: String,

    description: String,

    onClick: () -> Unit
) {

    Card(

        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 10.dp),

        shape =
            RoundedCornerShape(20.dp),

        onClick = onClick
    ) {

        Column(
            modifier =
                Modifier.padding(20.dp)
        ) {

            Text(

                text = title,

                fontSize = 20.sp,

                fontWeight = FontWeight.Bold
            )

            Spacer(
                modifier =
                    Modifier.height(6.dp)
            )

            Text(
                text = description
            )
        }
    }
}