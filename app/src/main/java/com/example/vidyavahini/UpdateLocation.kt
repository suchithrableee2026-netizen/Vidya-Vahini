package com.example.vidyavahini



import com.google.firebase.database.FirebaseDatabase

fun sendBusPing() {

    val ref = FirebaseDatabase
        .getInstance()
        .getReference("pingUpdates")

    val data = mapOf(
        "route" to "Sai College Route",
        "message" to "Bus crossed Bridge",
        "time" to "8:32 AM"
    )

    ref.push().setValue(data)
}