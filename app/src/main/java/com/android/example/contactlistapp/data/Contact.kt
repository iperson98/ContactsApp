package com.android.example.contactlistapp.data

import java.io.Serializable
import java.util.UUID

data class Contact(
    val id: String = UUID.randomUUID().toString(),
    val name: String,
    val phoneNumber: String,
    val email: String
) : Serializable
