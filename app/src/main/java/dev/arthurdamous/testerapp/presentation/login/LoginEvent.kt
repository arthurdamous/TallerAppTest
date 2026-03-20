package dev.arthurdamous.testerapp.presentation.login

sealed class LoginEvent {
    data object Success : LoginEvent()
    data class Error(val message: String) : LoginEvent()
}