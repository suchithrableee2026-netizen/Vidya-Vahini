package com.example.vidyavahini

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController

@Composable
fun SplashScreen(
    navController: NavHostController
) {

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(

                Brush.verticalGradient(

                    colors = listOf(
                        Color.White,
                        Color(0xFFEAF8E3)
                    )
                )
            )
    ) {

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),

            horizontalAlignment =
                Alignment.CenterHorizontally,

            verticalArrangement =
                Arrangement.Center
        ) {

            Spacer(modifier = Modifier.height(40.dp))

            // BUS EMOJI
            Text(
                text = "🚌",

                fontSize = 140.sp
            )

            Spacer(modifier = Modifier.height(20.dp))

            Text(
                text = "Vidya-Vahini",

                fontSize = 40.sp,

                fontWeight = FontWeight.Bold,

                color = Color(0xFF0E8F4D)
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "Waze for Rural Students.",

                fontSize = 22.sp,

                color = Color.Black
            )

            Spacer(modifier = Modifier.height(20.dp))

            Text(
                text =
                    "Students. Routes. Real-time. Together.",

                color = Color.Gray,

                fontSize = 18.sp
            )

            Spacer(modifier = Modifier.height(80.dp))

            Button(

                onClick = {

                    navController.navigate("login")
                },

                modifier = Modifier
                    .fillMaxWidth()
                    .height(58.dp),

                shape = RoundedCornerShape(18.dp),

                colors =
                    ButtonDefaults.buttonColors(
                        containerColor =
                            Color(0xFF0E8F4D)
                    )
            ) {

                Text(
                    text = "Get Started",

                    fontSize = 20.sp
                )
            }
        }
    }
}