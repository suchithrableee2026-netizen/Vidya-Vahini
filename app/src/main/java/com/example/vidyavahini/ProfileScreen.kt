package com.example.vidyavahini

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore

@Composable
fun ProfileScreen(

    navController: NavHostController

) {

    val currentUser =
        FirebaseAuth.getInstance().currentUser

    // USER DETAILS
    var userName by remember {
        mutableStateOf("")
    }

    var userEmail by remember {
        mutableStateOf("")
    }

    var userPhone by remember {
        mutableStateOf("")
    }

    var userGender by remember {
        mutableStateOf("")
    }

    var userDob by remember {
        mutableStateOf("")
    }

    // LOAD USER DATA
    LaunchedEffect(Unit) {

        currentUser?.uid?.let { uid ->

            FirebaseFirestore
                .getInstance()
                .collection("users")
                .document(uid)
                .get()

                .addOnSuccessListener { document ->

                    userName =
                        document.getString("name")
                            ?: ""

                    userPhone =
                        document.getString("phone")
                            ?: ""

                    userGender =
                        document.getString("gender")
                            ?: ""

                    userDob =
                        document.getString("dob")
                            ?: ""

                    userEmail =
                        document.getString("email")
                            ?: ""
                }
        }
    }

    // DARK MODE
    var darkMode by remember {
        mutableStateOf(false)
    }

    // NOTIFICATIONS
    var notificationEnabled by remember {
        mutableStateOf(true)
    }

    // DIALOGS
    var showEditDialog by remember {
        mutableStateOf(false)
    }

    var showNotificationDialog by remember {
        mutableStateOf(false)
    }

    // TEMP VALUES
    var tempName by remember {
        mutableStateOf("")
    }

    var tempPhone by remember {
        mutableStateOf("")
    }

    var tempGender by remember {
        mutableStateOf("")
    }

    var tempDob by remember {
        mutableStateOf("")
    }

    // COLORS
    val backgroundColor =
        if (darkMode)
            Color(0xFF101820)
        else
            Color(0xFFF4FFF5)

    val cardColor =
        if (darkMode)
            Color(0xFF1B2631)
        else
            Color.White

    val textColor =
        if (darkMode)
            Color.White
        else
            Color.Black

    Surface(

        modifier = Modifier.fillMaxSize(),

        color = backgroundColor

    ) {

        Column(

            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(
                    rememberScrollState()
                )
                .padding(16.dp)

        ) {

            Spacer(
                modifier = Modifier.height(10.dp)
            )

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

                    // BACK BUTTON
                    IconButton(

                        onClick = {

                            navController.popBackStack()
                        }

                    ) {

                        Icon(

                            Icons.Default.ArrowBack,

                            contentDescription = null,

                            tint = textColor
                        )
                    }

                    Spacer(
                        modifier = Modifier.width(6.dp)
                    )

                    Text(

                        text = "Profile",

                        fontSize = 32.sp,

                        fontWeight = FontWeight.Bold,

                        color = textColor
                    )
                }

                Icon(

                    Icons.Default.Notifications,

                    contentDescription = null,

                    tint = Color(0xFF00B248),

                    modifier = Modifier.size(30.dp)
                )
            }

            Spacer(
                modifier = Modifier.height(20.dp)
            )

            // PROFILE CARD
            Card(

                modifier = Modifier
                    .fillMaxWidth(),

                shape = RoundedCornerShape(24.dp),

                colors = CardDefaults.cardColors(
                    containerColor = cardColor
                )

            ) {

                Column(

                    modifier = Modifier
                        .padding(20.dp)

                ) {

                    Row(

                        verticalAlignment =
                            Alignment.CenterVertically

                    ) {

                        // PROFILE IMAGE
                        Box(

                            modifier = Modifier
                                .size(90.dp)
                                .background(
                                    Color(0xFF00B248),
                                    CircleShape
                                ),

                            contentAlignment =
                                Alignment.Center

                        ) {

                            Text(
                                text = "👨",
                                fontSize = 42.sp
                            )
                        }

                        Spacer(
                            modifier = Modifier.width(16.dp)
                        )

                        Column {

                            Text(

                                text = userName,

                                fontSize = 26.sp,

                                fontWeight = FontWeight.Bold,

                                color = textColor
                            )

                            Spacer(
                                modifier = Modifier.height(4.dp)
                            )

                            Text(

                                text = "Student",

                                color = Color(0xFF00B248),

                                fontSize = 18.sp
                            )

                            Spacer(
                                modifier = Modifier.height(8.dp)
                            )

                            if (userEmail.isNotEmpty()) {

                                Text(

                                    text = userEmail,

                                    color = textColor,

                                    fontSize = 16.sp
                                )
                            }

                            Spacer(
                                modifier = Modifier.height(6.dp)
                            )

                            if (userPhone.isNotEmpty()) {

                                Text(

                                    text = "📞 $userPhone",

                                    color = textColor,

                                    fontSize = 16.sp
                                )
                            }

                            Spacer(
                                modifier = Modifier.height(6.dp)
                            )

                            if (userGender.isNotEmpty()) {

                                Text(

                                    text =
                                        "⚧ Gender: $userGender",

                                    color = textColor,

                                    fontSize = 16.sp
                                )
                            }

                            Spacer(
                                modifier = Modifier.height(6.dp)
                            )

                            if (userDob.isNotEmpty()) {

                                Text(

                                    text =
                                        "🎂 DOB: $userDob",

                                    color = textColor,

                                    fontSize = 16.sp
                                )
                            }
                        }
                    }

                    Spacer(
                        modifier = Modifier.height(20.dp)
                    )

                    // EDIT PROFILE BUTTON
                    Button(

                        onClick = {

                            tempName = userName
                            tempPhone = userPhone
                            tempGender = userGender
                            tempDob = userDob

                            showEditDialog = true
                        },

                        colors = ButtonDefaults.buttonColors(
                            containerColor =
                                Color(0xFF00B248)
                        )

                    ) {

                        Icon(
                            Icons.Default.Edit,
                            contentDescription = null
                        )

                        Spacer(
                            modifier = Modifier.width(8.dp)
                        )

                        Text("Edit Profile")
                    }
                }
            }

            Spacer(
                modifier = Modifier.height(20.dp)
            )

            // SETTINGS CARD
            Card(

                modifier = Modifier
                    .fillMaxWidth(),

                shape = RoundedCornerShape(24.dp),

                colors = CardDefaults.cardColors(
                    containerColor = cardColor
                )

            ) {

                Column {

                    // NOTIFICATION SETTINGS
                    SettingItem(

                        title = "Notification Settings",

                        subtitle =
                            "Dark mode and notifications",

                        icon = Icons.Default.Notifications,

                        textColor = textColor

                    ) {

                        showNotificationDialog = true
                    }

                    Divider()

                    // PRIVACY
                    SettingItem(

                        title = "Privacy & Security",

                        subtitle =
                            "Manage your account security",

                        icon = Icons.Default.Security,

                        textColor = textColor

                    ) { }

                    Divider()

                    // HELP
                    SettingItem(

                        title = "Help & Support",

                        subtitle =
                            "Instructions to use app",

                        icon = Icons.Default.Help,

                        textColor = textColor

                    ) { }

                    Divider()

                    // ABOUT
                    SettingItem(

                        title = "About Vidya-Vahini",

                        subtitle =
                            "College bus tracking app",

                        icon = Icons.Default.Info,

                        textColor = textColor

                    ) { }
                }
            }

            Spacer(
                modifier = Modifier.height(20.dp)
            )

            // LOGOUT
            Card(

                modifier = Modifier
                    .fillMaxWidth()
                    .clickable {

                        FirebaseAuth
                            .getInstance()
                            .signOut()

                        navController.navigate(
                            "login"
                        ) {

                            popUpTo(0)
                        }
                    },

                shape = RoundedCornerShape(24.dp),

                colors = CardDefaults.cardColors(
                    containerColor = cardColor
                )

            ) {

                Row(

                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(20.dp),

                    verticalAlignment =
                        Alignment.CenterVertically

                ) {

                    Icon(

                        Icons.Default.Logout,

                        contentDescription = null,

                        tint = Color.Red
                    )

                    Spacer(
                        modifier = Modifier.width(12.dp)
                    )

                    Column {

                        Text(

                            text = "Logout",

                            color = Color.Red,

                            fontSize = 20.sp,

                            fontWeight = FontWeight.Bold
                        )

                        Text(

                            text =
                                "Sign out from your account",

                            color = Color.Gray
                        )
                    }
                }
            }

            Spacer(
                modifier = Modifier.height(20.dp)
            )
        }
    }

    // EDIT PROFILE DIALOG
    if (showEditDialog) {

        AlertDialog(

            onDismissRequest = {

                showEditDialog = false
            },

            title = {

                Text("Edit Profile")
            },

            text = {

                Column {

                    OutlinedTextField(

                        value = tempName,

                        onValueChange = {

                            tempName = it
                        },

                        label = {
                            Text("Student Name")
                        }
                    )

                    Spacer(
                        modifier = Modifier.height(10.dp)
                    )

                    OutlinedTextField(

                        value = tempPhone,

                        onValueChange = {

                            tempPhone = it
                        },

                        label = {
                            Text("Phone Number")
                        }
                    )

                    Spacer(
                        modifier = Modifier.height(10.dp)
                    )

                    OutlinedTextField(

                        value = tempGender,

                        onValueChange = {

                            tempGender = it
                        },

                        label = {
                            Text("Gender")
                        }
                    )

                    Spacer(
                        modifier = Modifier.height(10.dp)
                    )

                    OutlinedTextField(

                        value = tempDob,

                        onValueChange = {

                            tempDob = it
                        },

                        label = {
                            Text("Date of Birth")
                        }
                    )
                }
            },

            confirmButton = {

                Button(

                    onClick = {

                        val uid =
                            currentUser?.uid ?: ""

                        val updatedData =
                            hashMapOf(

                                "name" to tempName,

                                "phone" to tempPhone,

                                "gender" to tempGender,

                                "dob" to tempDob,

                                "email" to userEmail
                            )

                        FirebaseFirestore
                            .getInstance()
                            .collection("users")
                            .document(uid)
                            .set(updatedData)

                        userName = tempName
                        userPhone = tempPhone
                        userGender = tempGender
                        userDob = tempDob

                        showEditDialog = false
                    }

                ) {

                    Text("Save")
                }
            },

            dismissButton = {

                TextButton(

                    onClick = {

                        showEditDialog = false
                    }

                ) {

                    Text("Cancel")
                }
            }
        )
    }

    // NOTIFICATION SETTINGS
    if (showNotificationDialog) {

        AlertDialog(

            onDismissRequest = {

                showNotificationDialog = false
            },

            title = {

                Text(
                    text = "Notification Settings"
                )
            },

            text = {

                Column {

                    // NOTIFICATION SWITCH
                    Row(

                        modifier = Modifier
                            .fillMaxWidth(),

                        horizontalArrangement =
                            Arrangement.SpaceBetween,

                        verticalAlignment =
                            Alignment.CenterVertically

                    ) {

                        Text(
                            text = "Enable Notifications"
                        )

                        Switch(

                            checked = notificationEnabled,

                            onCheckedChange = {

                                notificationEnabled = it
                            }
                        )
                    }

                    Spacer(
                        modifier = Modifier.height(16.dp)
                    )

                    // DARK MODE SWITCH
                    Row(

                        modifier = Modifier
                            .fillMaxWidth(),

                        horizontalArrangement =
                            Arrangement.SpaceBetween,

                        verticalAlignment =
                            Alignment.CenterVertically

                    ) {

                        Text(

                            text =
                                if (darkMode)
                                    "Dark Mode"
                                else
                                    "Light Mode"
                        )

                        Switch(

                            checked = darkMode,

                            onCheckedChange = {

                                darkMode = it
                            }
                        )
                    }
                }
            },

            confirmButton = {

                Button(

                    onClick = {

                        showNotificationDialog = false
                    }

                ) {

                    Text("Done")
                }
            }
        )
    }
}

@Composable
fun SettingItem(

    title: String,

    subtitle: String,

    icon: androidx.compose.ui.graphics.vector.ImageVector,

    textColor: Color,

    onClick: () -> Unit

) {

    Row(

        modifier = Modifier
            .fillMaxWidth()
            .clickable {

                onClick()
            }
            .padding(18.dp),

        horizontalArrangement =
            Arrangement.SpaceBetween,

        verticalAlignment =
            Alignment.CenterVertically

    ) {

        Row(

            verticalAlignment =
                Alignment.CenterVertically

        ) {

            Icon(

                icon,

                contentDescription = null,

                tint = Color(0xFF00B248)
            )

            Spacer(
                modifier = Modifier.width(12.dp)
            )

            Column {

                Text(

                    text = title,

                    color = textColor,

                    fontSize = 18.sp,

                    fontWeight = FontWeight.SemiBold
                )

                Text(

                    text = subtitle,

                    color = Color.Gray
                )
            }
        }

        Icon(

            Icons.Default.KeyboardArrowRight,

            contentDescription = null,

            tint = Color.Gray
        )
    }
}