package com.example.vidyavahini

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.google.firebase.auth.FirebaseAuth

@Composable
fun LoginScreen(

    navController: NavHostController

) {

    val context = LocalContext.current

    // EMAIL
    var email by remember {
        mutableStateOf("")
    }

    // PASSWORD
    var password by remember {
        mutableStateOf("")
    }

    // PASSWORD VISIBILITY
    var passwordVisible by remember {
        mutableStateOf(false)
    }

    // LOADING
    var loading by remember {
        mutableStateOf(false)
    }

    Box(

        modifier = Modifier
            .fillMaxSize()
            .background(

                brush = Brush.verticalGradient(

                    listOf(

                        Color(0xFFE8FFF0),

                        Color.White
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

            // BUS ICON
            Text(
                text = "🚌",
                fontSize = 90.sp
            )

            Spacer(
                modifier = Modifier.height(10.dp)
            )

            // APP NAME
            Text(

                text = "Vidya-Vahini",

                fontSize = 34.sp,

                fontWeight = FontWeight.Bold,

                color = Color(0xFF0E8F4D)
            )

            Spacer(
                modifier = Modifier.height(30.dp)
            )

            // LOGIN CARD
            Card(

                modifier = Modifier
                    .fillMaxWidth(),

                shape = RoundedCornerShape(24.dp)

            ) {

                Column(

                    modifier = Modifier
                        .padding(20.dp)

                ) {

                    Text(

                        text = "Welcome Back!",

                        fontSize = 28.sp,

                        fontWeight = FontWeight.Bold
                    )

                    Spacer(
                        modifier = Modifier.height(6.dp)
                    )

                    Text(
                        text = "Login to continue",
                        color = Color.Gray
                    )

                    Spacer(
                        modifier = Modifier.height(24.dp)
                    )

                    // EMAIL FIELD
                    OutlinedTextField(

                        value = email,

                        onValueChange = {

                            email = it
                        },

                        modifier =
                            Modifier.fillMaxWidth(),

                        label = {
                            Text("Email")
                        },

                        shape =
                            RoundedCornerShape(16.dp)
                    )

                    Spacer(
                        modifier = Modifier.height(16.dp)
                    )

                    // PASSWORD FIELD
                    OutlinedTextField(

                        value = password,

                        onValueChange = {

                            password = it
                        },

                        modifier =
                            Modifier.fillMaxWidth(),

                        label = {
                            Text("Password")
                        },

                        visualTransformation =

                            if (passwordVisible)
                                VisualTransformation.None
                            else
                                PasswordVisualTransformation(),

                        trailingIcon = {

                            IconButton(

                                onClick = {

                                    passwordVisible =
                                        !passwordVisible
                                }

                            ) {

                                Icon(

                                    imageVector =

                                        if (passwordVisible)
                                            Icons.Default.Visibility
                                        else
                                            Icons.Default.VisibilityOff,

                                    contentDescription = null
                                )
                            }
                        },

                        shape =
                            RoundedCornerShape(16.dp)
                    )

                    Spacer(
                        modifier = Modifier.height(24.dp)
                    )

                    // LOGIN BUTTON
                    Button(

                        onClick = {

                            if (

                                email.isEmpty() ||

                                password.isEmpty()

                            ) {

                                Toast.makeText(

                                    context,

                                    "Enter Email and Password",

                                    Toast.LENGTH_SHORT

                                ).show()

                                return@Button
                            }

                            loading = true

                            FirebaseAuth
                                .getInstance()
                                .signInWithEmailAndPassword(
                                    email,
                                    password
                                )

                                .addOnSuccessListener {

                                    loading = false

                                    Toast.makeText(

                                        context,

                                        "Login Success",

                                        Toast.LENGTH_SHORT

                                    ).show()

                                    navController.navigate(
                                        "routes"
                                    )
                                }

                                .addOnFailureListener {

                                    loading = false

                                    Toast.makeText(

                                        context,

                                        it.message,

                                        Toast.LENGTH_LONG

                                    ).show()
                                }
                        },

                        modifier = Modifier
                            .fillMaxWidth()
                            .height(56.dp),

                        shape =
                            RoundedCornerShape(16.dp),

                        colors =
                            ButtonDefaults.buttonColors(
                                containerColor =
                                    Color(0xFF0E8F4D)
                            )
                    ) {

                        if (loading) {

                            CircularProgressIndicator(
                                color = Color.White
                            )

                        } else {

                            Text(
                                text = "Login",
                                fontSize = 18.sp
                            )
                        }
                    }

                    Spacer(
                        modifier = Modifier.height(20.dp)
                    )

                    // CREATE ACCOUNT
                    Row(

                        modifier =
                            Modifier.fillMaxWidth(),

                        horizontalArrangement =
                            Arrangement.Center

                    ) {

                        Text(
                            text =
                                "Don't have an account?"
                        )

                        Spacer(
                            modifier = Modifier.width(6.dp)
                        )

                        TextButton(

                            onClick = {

                                navController.navigate(
                                    "create_account"
                                )
                            }

                        ) {

                            Text(
                                text = "Create Account"
                            )
                        }
                    }
                }
            }
        }
    }
}