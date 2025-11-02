package fia.mobile.myapplication.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import fia.mobile.myapplication.FormViewModel

@Composable
fun FormScreen(viewModel: FormViewModel = viewModel()) { // ✅ pakai viewModel() dari Compose
    val scrollState = rememberScrollState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(scrollState),
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Form Input Data",
            style = MaterialTheme.typography.titleLarge
        )

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = viewModel.firstName.value,
            onValueChange = { viewModel.firstName.value = it },
            label = { Text("Nama Depan") },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = viewModel.lastName.value,
            onValueChange = { viewModel.lastName.value = it },
            label = { Text("Nama Belakang") },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = viewModel.email.value,
            onValueChange = { viewModel.email.value = it },
            label = { Text("Email") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
            modifier = Modifier.fillMaxWidth()
        )

        if (viewModel.nameError.value.isNotEmpty()) {
            Text(viewModel.nameError.value, color = MaterialTheme.colorScheme.error)
        }

        if (viewModel.emailError.value.isNotEmpty()) {
            Text(viewModel.emailError.value, color = MaterialTheme.colorScheme.error)
        }

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = { viewModel.validateForm() },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Submit")
        }

        if (viewModel.showResult.value) {
            Spacer(modifier = Modifier.height(16.dp))
            Text("Nama Lengkap: ${viewModel.getFullName()}")
            Text("Email: ${viewModel.email.value}")
        }
    }
}
