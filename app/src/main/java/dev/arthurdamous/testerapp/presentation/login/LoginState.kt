package dev.arthurdamous.testerapp.presentation.login

data class LoginState(
    val email: String = String(),
    val password: String = String(),
    val isLoading: Boolean = false,
    val loginSuccessful: Boolean = false
)
