package com.cruz.record.screens.login

interface LoginContract {
    interface View {
        fun navigateToDashboard(username: String)
        fun navigateToRegister()
        fun showMessage(message: String)

    }

    interface Presenter {
        fun onLoginClicked(username: String,password: String)
        fun onRegisterClicked()

        fun onGoogleOrAppleClicked()
    }
}