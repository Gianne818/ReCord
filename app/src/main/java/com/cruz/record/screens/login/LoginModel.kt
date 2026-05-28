package com.cruz.record.screens.login

import com.cruz.record.data.UserRepository

class LoginModel {
    fun login(username: String, password: String) : Boolean {
        return UserRepository.login(username, password)
    }
}