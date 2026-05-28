package com.cruz.record.screens.register

interface RegisterContract {
    interface View {
        fun navigateToLogin()
        fun showMessage(message: String)
    }

    interface Presenter {
        fun onSubmitClicked(username: String, password: String, confirmPassword: String)
        fun onProceedLoginClicked()

        fun onGoogleOrAppleClicked()
    }
}