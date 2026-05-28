package com.cruz.record.screens.register

import android.content.Intent

class RegisterPresenter(private var view: RegisterContract.View, private var model: RegisterModel): RegisterContract.Presenter {
    override fun onProceedLoginClicked() {
        view.navigateToLogin()
    }

    override fun onSubmitClicked(username: String, password: String, confirmPassword: String) {
        if(model.register(username, password, confirmPassword)){
            view.showMessage("Register Success!")
            view.navigateToLogin()
        } else {
            view.showMessage("Invalid Credentials!")
        }
    }
    override fun onGoogleOrAppleClicked() {
        view.showMessage("Coming Soon!")
    }
}