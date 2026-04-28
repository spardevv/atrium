package com.atrium.ui.login

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.atrium.domain.usecase.LoginUseCase
import kotlinx.coroutines.launch

class LoginViewModel(private val loginUseCase: LoginUseCase) : ViewModel() {
    var username by mutableStateOf("")
    var password by mutableStateOf("")
    var isLoading by mutableStateOf(false)
        private set
    var loginResult by mutableStateOf<Result<Unit>?>(null)
        private set

    fun onLoginClick() {
        viewModelScope.launch {
            isLoading = true
            loginResult = null
            val result = loginUseCase(username, password)
            loginResult = result.map { }
            isLoading = false
        }
    }
}
