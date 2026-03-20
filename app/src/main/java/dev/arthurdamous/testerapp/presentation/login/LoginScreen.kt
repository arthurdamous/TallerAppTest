package dev.arthurdamous.testerapp.presentation.login

import android.widget.Toast
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import dev.arthurdamous.testerapp.core.ui.theme.TesterAppTheme
import kotlinx.coroutines.flow.asStateFlow

@Composable
fun LoginScreen(
    modifier: Modifier = Modifier,
    innerPaddingValues: PaddingValues,
    viewModel: LoginViewModel
) {

    LaunchedEffect(true) {
        viewModel.events.collect { event ->
            when (event) {
                is LoginEvent.Error -> {
                    //Toast.makeText(LocalContext, event.message, Toast.LENGTH_LONG)
                    println(event.message)
                }

                LoginEvent.Success -> {
                   // Toast.makeText(this, "Login successful", Toast.LENGTH_LONG)
                    println("Success")

                }
            }
        }
    }

    val state = viewModel.state.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(innerPaddingValues),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        if (state.value.isLoading) {
            CircularProgressIndicator()
        } else {
            OutlinedTextField(
                value = state.value.email,
                onValueChange = {
                    viewModel.updateEmail(it)
                },
                label = {
                    Text("Email")
                },
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Email
                )
            )

            OutlinedTextField(
                value = state.value.password,
                onValueChange = {
                    viewModel.updatePassword(it)
                },
                label = {
                    Text("Password")
                },
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Password
                )
            )

            Button(
                modifier = Modifier.fillMaxWidth(0.7f),
                onClick = {
                    viewModel.login(true)
                }
            ) {
                Text("Login with Success")
            }

            Button(
                modifier = Modifier.fillMaxWidth(0.7f),
                onClick = {
                    viewModel.login(false)
                }
            ) {
                Text("Login with Error")
            }
        }
    }
}