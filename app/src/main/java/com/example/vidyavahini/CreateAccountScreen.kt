package com.example.vidyavahini

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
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
import com.google.firebase.auth.ktx.userProfileChangeRequest
import com.google.firebase.firestore.FirebaseFirestore

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CreateAccountScreen(

    navController: NavHostController

) {

    val context = LocalContext.current

    // USER INPUTS
    var name by remember {
        mutableStateOf("")
    }

    var phone by remember {
        mutableStateOf("")
    }

    var gender by remember {
        mutableStateOf("")
    }

    var dob by remember {
        mutableStateOf("")
    }

    var email by remember {
        mutableStateOf("")
    }

    var password by remember {
        mutableStateOf("")
    }

    var confirmPassword by remember {
        mutableStateOf("")
    }

    // GENDER DROPDOWN
    var genderExpanded by remember {
        mutableStateOf(false)
    }

    // PASSWORD VISIBILITY
    var passwordVisible by remember {
        mutableStateOf(false)
    }

    var confirmPasswordVisible by remember {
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

                    colors = listOf(

                        Color(0xFFE8FFF0),

                        Color.White
                    )
                )
            )

    ) {

        Column(

            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(
                    rememberScrollState()
                )
                .padding(20.dp),

            horizontalAlignment =
                Alignment.CenterHorizontally

        ) {

            Spacer(
                modifier = Modifier.height(20.dp)
            )

            // TOP BAR
            Row(

                modifier = Modifier
                    .fillMaxWidth(),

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

                    text = "Create Account",

                    fontSize = 30.sp,

                    fontWeight = FontWeight.Bold
                )
            }

            Spacer(
                modifier = Modifier.height(25.dp)
            )

            // ICON
            Text(
                text = "🚌",
                fontSize = 70.sp
            )

            Spacer(
                modifier = Modifier.height(10.dp)
            )

            Text(

                text = "Vidya-Vahini",

                fontSize = 32.sp,

                fontWeight = FontWeight.Bold,

                color = Color(0xFF00B248)
            )

            Spacer(
                modifier = Modifier.height(30.dp)
            )

            // NAME
            OutlinedTextField(

                value = name,

                onValueChange = {

                    name = it
                },

                modifier = Modifier.fillMaxWidth(),

                label = {
                    Text("Student Name")
                },

                shape = RoundedCornerShape(16.dp)
            )

            Spacer(
                modifier = Modifier.height(14.dp)
            )

            // PHONE
            OutlinedTextField(

                value = phone,

                onValueChange = {

                    phone = it
                },

                modifier = Modifier.fillMaxWidth(),

                label = {
                    Text("Phone Number")
                },

                shape = RoundedCornerShape(16.dp)
            )

            Spacer(
                modifier = Modifier.height(14.dp)
            )

            // GENDER DROPDOWN
            ExposedDropdownMenuBox(

                expanded = genderExpanded,

                onExpandedChange = {

                    genderExpanded =
                        !genderExpanded
                }

            ) {

                OutlinedTextField(

                    value = gender,

                    onValueChange = { },

                    modifier = Modifier
                        .fillMaxWidth()
                        .menuAnchor(),

                    readOnly = true,

                    label = {
                        Text("Gender")
                    },

                    trailingIcon = {

                        ExposedDropdownMenuDefaults
                            .TrailingIcon(
                                expanded = genderExpanded
                            )
                    },

                    shape = RoundedCornerShape(16.dp)
                )

                ExposedDropdownMenu(

                    expanded = genderExpanded,

                    onDismissRequest = {

                        genderExpanded = false
                    }

                ) {

                    DropdownMenuItem(

                        text = {
                            Text("Male")
                        },

                        onClick = {

                            gender = "Male"

                            genderExpanded = false
                        }
                    )

                    DropdownMenuItem(

                        text = {
                            Text("Female")
                        },

                        onClick = {

                            gender = "Female"

                            genderExpanded = false
                        }
                    )

                    DropdownMenuItem(

                        text = {
                            Text("Other")
                        },

                        onClick = {

                            gender = "Other"

                            genderExpanded = false
                        }
                    )
                }
            }

            Spacer(
                modifier = Modifier.height(14.dp)
            )

            // DOB
            OutlinedTextField(

                value = dob,

                onValueChange = {

                    dob = it
                },

                modifier = Modifier.fillMaxWidth(),

                label = {
                    Text("Date of Birth")
                },

                placeholder = {
                    Text("DD/MM/YYYY")
                },

                shape = RoundedCornerShape(16.dp)
            )

            Spacer(
                modifier = Modifier.height(14.dp)
            )

            // EMAIL
            OutlinedTextField(

                value = email,

                onValueChange = {

                    email = it
                },

                modifier = Modifier.fillMaxWidth(),

                label = {
                    Text("Email Address")
                },

                shape = RoundedCornerShape(16.dp)
            )

            Spacer(
                modifier = Modifier.height(14.dp)
            )

            // PASSWORD
            OutlinedTextField(

                value = password,

                onValueChange = {

                    password = it
                },

                modifier = Modifier.fillMaxWidth(),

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

                shape = RoundedCornerShape(16.dp)
            )

            Spacer(
                modifier = Modifier.height(14.dp)
            )

            // CONFIRM PASSWORD
            OutlinedTextField(

                value = confirmPassword,

                onValueChange = {

                    confirmPassword = it
                },

                modifier = Modifier.fillMaxWidth(),

                label = {
                    Text("Confirm Password")
                },

                visualTransformation =

                    if (confirmPasswordVisible)
                        VisualTransformation.None
                    else
                        PasswordVisualTransformation(),

                trailingIcon = {

                    IconButton(

                        onClick = {

                            confirmPasswordVisible =
                                !confirmPasswordVisible
                        }

                    ) {

                        Icon(

                            imageVector =

                                if (confirmPasswordVisible)
                                    Icons.Default.Visibility
                                else
                                    Icons.Default.VisibilityOff,

                            contentDescription = null
                        )
                    }
                },

                shape = RoundedCornerShape(16.dp)
            )

            Spacer(
                modifier = Modifier.height(28.dp)
            )

            // CREATE ACCOUNT BUTTON
            Button(

                onClick = {

                    if (

                        name.isEmpty() ||

                        phone.isEmpty() ||

                        gender.isEmpty() ||

                        dob.isEmpty() ||

                        email.isEmpty() ||

                        password.isEmpty() ||

                        confirmPassword.isEmpty()

                    ) {

                        Toast.makeText(

                            context,

                            "Fill all details",

                            Toast.LENGTH_SHORT

                        ).show()

                        return@Button
                    }

                    if (password != confirmPassword) {

                        Toast.makeText(

                            context,

                            "Passwords do not match",

                            Toast.LENGTH_SHORT

                        ).show()

                        return@Button
                    }

                    loading = true

                    FirebaseAuth
                        .getInstance()
                        .createUserWithEmailAndPassword(
                            email,
                            password
                        )

                        .addOnSuccessListener {

                            val user =
                                FirebaseAuth
                                    .getInstance()
                                    .currentUser

                            // SAVE NAME
                            val profileUpdates =
                                userProfileChangeRequest {

                                    displayName = name
                                }

                            user?.updateProfile(
                                profileUpdates
                            )

                            // SAVE DETAILS
                            val userData = hashMapOf(

                                "name" to name,

                                "phone" to phone,

                                "gender" to gender,

                                "dob" to dob,

                                "email" to email
                            )

                            FirebaseFirestore
                                .getInstance()
                                .collection("users")
                                .document(user!!.uid)
                                .set(userData)

                            loading = false

                            Toast.makeText(

                                context,

                                "Account Created Successfully",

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
                    .height(58.dp),

                shape = RoundedCornerShape(18.dp),

                colors = ButtonDefaults.buttonColors(
                    containerColor =
                        Color(0xFF00B248)
                )

            ) {

                if (loading) {

                    CircularProgressIndicator(
                        color = Color.White
                    )

                } else {

                    Text(

                        text = "Create Account",

                        fontSize = 20.sp
                    )
                }
            }

            Spacer(
                modifier = Modifier.height(20.dp)
            )

            // LOGIN
            TextButton(

                onClick = {

                    navController.navigate(
                        "login"
                    )
                }

            ) {

                Text(

                    text =
                        "Already have an account? Login",

                    color = Color(0xFF00B248),

                    fontSize = 16.sp
                )
            }

            Spacer(
                modifier = Modifier.height(20.dp)
            )
        }
    }
}