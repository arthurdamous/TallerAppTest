package dev.arthurdamous.testerapp.presentation.login

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dev.arthurdamous.testerapp.domain.use_case.Login
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class LoginViewModel(
    private val loginUseCase: Login = Login()
) : ViewModel() {

    var state = MutableStateFlow(LoginState())
        private set

    private val _events = MutableSharedFlow<LoginEvent>()
    val events = _events.asSharedFlow()

    fun login(hasToBeSuccess: Boolean) {
        viewModelScope.launch {
            try {
                loginUseCase(
                    hasToBeSuccess = hasToBeSuccess,
                    email = state.value.email,
                    password = state.value.password
                ).onStart {
                    state.update {
                        it.copy(
                            isLoading = true
                        )
                    }
                }.collectLatest { result ->
                    state.update {
                        it.copy(
                            loginSuccessful = result == true
                        )
                    }

                }
            } catch (e: Exception) {
                state.update {
                    it.copy(
                        loginSuccessful = false
                    )
                }
                _events.emit(
                    LoginEvent.Error(
                        "Error on Logging"
                    )
                )
            }
        }
    }

    fun updateEmail(email: String) {
        state.update {
            it.copy(
                email = email
            )
        }
    }

    fun updatePassword(password: String) {
        state.update {
            it.copy(
                password = password
            )
        }
    }

}