package mx.edu.utng.eapd.security01.models

import android.provider.ContactsContract

data class LoginRequest(
    val email: String,
    val password: String
)