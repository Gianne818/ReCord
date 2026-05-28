package com.cruz.record.screens.login

class LoginPresenter(private val view : LoginContract.View, private val model : LoginModel) : LoginContract.Presenter {
    override fun onLoginClicked(username : String, password : String) {
        if(model.login(username, password)){
            view.showMessage("Login Success!")
            view.navigateToDashboard(username)
        } else {
            view.showMessage("Invalid Credentials!")
        }
    }

    override fun onRegisterClicked() {
        view.navigateToRegister()
    }

    override fun onGoogleOrAppleClicked() {
        view.showMessage("Coming Soon!")
    }
}