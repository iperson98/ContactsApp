package com.android.example.contactlistapp.domain

import androidx.compose.runtime.Composable
import androidx.compose.runtime.saveable.rememberSaveable

@Composable
fun rememberContactState(): ContactState {
    return rememberSaveable(saver = ContactState.Saver) {
        ContactState()
    }
}