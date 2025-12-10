package com.android.example.contactlistapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import com.android.example.contactlistapp.domain.rememberContactState
import com.android.example.contactlistapp.ui.AddEditScreen
import com.android.example.contactlistapp.ui.contact_list.ContactListScreen
import com.android.example.contactlistapp.ui.theme.ContactListAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ContactListAppTheme {
                val contactState = rememberContactState()
                var screen by rememberSaveable { mutableStateOf("list") }
                var contactId by rememberSaveable { mutableStateOf<String?>(null) }

                when (screen) {
                    "list" -> {
                        ContactListScreen(contactState) {
                            contactId = it
                            screen = "add_edit"
                        }
                    }

                    "add_edit" -> {
                        AddEditScreen(contactState, contactId) {
                            contactId = null
                            screen = "list"
                        }
                    }

                    else -> Unit

                }
            }
        }
    }
}