package com.android.example.contactlistapp.domain

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.Saver
import androidx.compose.runtime.saveable.listSaver
import androidx.compose.runtime.setValue
import com.android.example.contactlistapp.data.Contact

class ContactState(initialContacts: List<Contact> = defaultItems) {

    var contacts by mutableStateOf(initialContacts)
        private set
    var searchContacts by mutableStateOf(initialContacts)
        private set

    var query by mutableStateOf("")
        private set

    var currentName by mutableStateOf("")
        private set
    var currentPhoneNumber by mutableStateOf("")
        private set
    var currentEmail by mutableStateOf("")
        private set

    fun initContact(contactId: String? = null) {
        val contact = getContact(contactId)
        currentName = contact?.name ?: ""
        currentPhoneNumber = contact?.phoneNumber ?: ""
        currentEmail = contact?.email ?: ""
    }

    fun search(q: String) {
        query = q.trim()
        searchContacts = if (query.isBlank()) {
            contacts
        } else {
            contacts.filter {
                it.name.startsWith(query, ignoreCase = true) ||
                        it.phoneNumber.startsWith(query, ignoreCase = true) ||
                        it.email.startsWith(query, ignoreCase = true)
            }
        }
    }

    fun saveContact(contactId: String?) {
        if (contactId == null) {
            contacts += Contact(
                name = currentName,
                phoneNumber = currentPhoneNumber,
                email = currentEmail
            )
        } else {
            updateContact(contactId)
        }
        syncContacts()
    }

    private fun updateContact(contactId: String) {
        contacts = contacts.map {
            if (it.id == contactId) {
                it.copy(
                    name = currentName,
                    phoneNumber = currentPhoneNumber,
                    email = currentEmail
                )
            } else {
                it
            }
        }
    }

    fun updateName(name: String) {
        currentName = name
    }

    fun updatePhoneNumber(phoneNumber: String) {
        currentPhoneNumber = phoneNumber
    }

    fun updateEmail(email: String) {
        currentEmail = email
    }

    fun getContact(id: String?): Contact? {
        return contacts.firstOrNull { it.id == id }
    }

    fun deleteContact(id: String) {
        contacts = contacts.filter { it.id != id }
        syncContacts()
    }

    private fun syncContacts() {
        search(query)
    }

    companion object {
        val Saver: Saver<ContactState, Any> = listSaver(
            save = { state -> state.contacts },
            restore = { list -> ContactState(list) }
        )
    }

}

private val defaultItems = listOf(
    Contact(name = "John Doe", phoneNumber = "123-456-7890", email = "john.doe@example.com"),
    Contact(
        name = "Jane Smith",
        phoneNumber = "123-456-7891",
        email = "jane.smith@example.com"
    ),
    Contact(
        name = "Bob Johnson",
        phoneNumber = "123-456-7892",
        email = "bob.johnson@example.com"
    ),
    Contact(
        name = "Alice Brown",
        phoneNumber = "123-456-7893",
        email = "alice.brown@example.com"
    ),
    Contact(
        name = "Charlie Davis",
        phoneNumber = "123-456-7894",
        email = "charlie.davis@example.com"
    ),
    Contact(
        name = "Emily Wilson",
        phoneNumber = "123-456-7895",
        email = "emily.wilson@example.com"
    ),
    Contact(
        name = "Frank Miller",
        phoneNumber = "123-456-7896",
        email = "frank.miller@example.com"
    ),
    Contact(
        name = "Grace Taylor",
        phoneNumber = "123-456-7897",
        email = "grace.taylor@example.com"
    ),
    Contact(
        name = "Henry Anderson",
        phoneNumber = "123-456-7898",
        email = "henry.anderson@example.com"
    ),
    Contact(
        name = "Isabella Thomas",
        phoneNumber = "123-456-7899",
        email = "isabella.thomas@example.com"
    ),
    Contact(
        name = "Jack Moore",
        phoneNumber = "123-456-7800",
        email = "jack.moore@example.com"
    ),
    Contact(
        name = "Karen Martin",
        phoneNumber = "123-456-7801",
        email = "karen.martin@example.com"
    ),
    Contact(
        name = "Liam Jackson",
        phoneNumber = "123-456-7802",
        email = "liam.jackson@example.com"
    ),
    Contact(name = "Mia White", phoneNumber = "123-456-7803", email = "mia.white@example.com"),
    Contact(
        name = "Noah Harris",
        phoneNumber = "123-456-7804",
        email = "noah.harris@example.com"
    ),
    Contact(
        name = "Olivia Clark",
        phoneNumber = "123-456-7805",
        email = "olivia.clark@example.com"
    ),
    Contact(
        name = "Paul Lewis",
        phoneNumber = "123-456-7806",
        email = "paul.lewis@example.com"
    ),
    Contact(name = "Quinn Lee", phoneNumber = "123-456-7807", email = "quinn.lee@example.com"),
    Contact(
        name = "Ryan Walker",
        phoneNumber = "123-456-7808",
        email = "ryan.walker@example.com"
    ),
    Contact(
        name = "Sophia Hall",
        phoneNumber = "123-456-7809",
        email = "sophia.hall@example.com"
    ),
    Contact(
        name = "Thomas Allen",
        phoneNumber = "123-456-7810",
        email = "thomas.allen@example.com"
    ),
    Contact(name = "Uma Young", phoneNumber = "123-456-7811", email = "uma.young@example.com"),
    Contact(
        name = "Victor King",
        phoneNumber = "123-456-7812",
        email = "victor.king@example.com"
    ),
    Contact(
        name = "Wendy Scott",
        phoneNumber = "123-456-7813",
        email = "wendy.scott@example.com"
    ),
    Contact(
        name = "Xavier Green",
        phoneNumber = "123-456-7814",
        email = "xavier.green@example.com"
    ),
    Contact(
        name = "Yara Adams",
        phoneNumber = "123-456-7815",
        email = "yara.adams@example.com"
    ),
    Contact(
        name = "Zane Baker",
        phoneNumber = "123-456-7816",
        email = "zane.baker@example.com"
    ),
    Contact(
        name = "Ava Nelson",
        phoneNumber = "123-456-7817",
        email = "ava.nelson@example.com"
    ),
    Contact(
        name = "Benjamin Carter",
        phoneNumber = "123-456-7818",
        email = "benjamin.carter@example.com"
    ),
    Contact(
        name = "Chloe Mitchell",
        phoneNumber = "123-456-7819",
        email = "chloe.mitchell@example.com"
    ),
    Contact(
        name = "Daniel Perez",
        phoneNumber = "123-456-7820",
        email = "daniel.perez@example.com"
    ),
    Contact(
        name = "Ella Roberts",
        phoneNumber = "123-456-7821",
        email = "ella.roberts@example.com"
    ),
    Contact(
        name = "Finn Turner",
        phoneNumber = "123-456-7822",
        email = "finn.turner@example.com"
    ),
    Contact(
        name = "Gabriella Phillips",
        phoneNumber = "123-456-7823",
        email = "gabriella.phillips@example.com"
    ),
    Contact(
        name = "Harrison Campbell",
        phoneNumber = "123-456-7824",
        email = "harrison.campbell@example.com"
    ),
    Contact(
        name = "Ivy Parker",
        phoneNumber = "123-456-7825",
        email = "ivy.parker@example.com"
    ),
    Contact(
        name = "Jacob Evans",
        phoneNumber = "123-456-7826",
        email = "jacob.evans@example.com"
    ),
    Contact(
        name = "Kylie Edwards",
        phoneNumber = "123-456-7827",
        email = "kylie.edwards@example.com"
    ),
    Contact(
        name = "Logan Collins",
        phoneNumber = "123-456-7828",
        email = "logan.collins@example.com"
    ),
    Contact(
        name = "Maya Stewart",
        phoneNumber = "123-456-7829",
        email = "maya.stewart@example.com"
    ),
    Contact(
        name = "Nathan Sanchez",
        phoneNumber = "123-456-7830",
        email = "nathan.sanchez@example.com"
    ),
    Contact(
        name = "Olive Morris",
        phoneNumber = "123-456-7831",
        email = "olive.morris@example.com"
    ),
    Contact(
        name = "Parker Rogers",
        phoneNumber = "123-456-7832",
        email = "parker.rogers@example.com"
    ),
    Contact(
        name = "Quincy Reed",
        phoneNumber = "123-456-7833",
        email = "quincy.reed@example.com"
    ),
    Contact(name = "Ruby Cook", phoneNumber = "123-456-7834", email = "ruby.cook@example.com"),
    Contact(
        name = "Samuel Morgan",
        phoneNumber = "123-456-7835",
        email = "samuel.morgan@example.com"
    ),
    Contact(
        name = "Tessa Bell",
        phoneNumber = "123-456-7836",
        email = "tessa.bell@example.com"
    ),
    Contact(
        name = "Ulysses Murphy",
        phoneNumber = "123-456-7837",
        email = "ulysses.murphy@example.com"
    )
)
