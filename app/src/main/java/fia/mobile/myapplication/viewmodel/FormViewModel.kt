package fia.mobile.myapplication

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel

class FormViewModel : ViewModel() {
    var firstName = mutableStateOf("")
    var lastName = mutableStateOf("")
    var email = mutableStateOf("")

    var nameError = mutableStateOf("")
    var emailError = mutableStateOf("")
    var showResult = mutableStateOf(false)

    fun validateForm(): Boolean {
        var isValid = true

        if (firstName.value.isBlank() || lastName.value.isBlank()) {
            nameError.value = "Nama tidak boleh kosong"
            isValid = false
        } else nameError.value = ""

        if (!email.value.contains("@")) {
            emailError.value = "Email tidak valid"
            isValid = false
        } else emailError.value = ""

        if (isValid) {
            showResult.value = true
        }

        return isValid
    }

    fun getFullName(): String {
        return "${firstName.value} ${lastName.value}"
    }
}
