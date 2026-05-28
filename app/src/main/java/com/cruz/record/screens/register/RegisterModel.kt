package com.cruz.record.screens.register

import com.cruz.record.data.UserRepository

class RegisterModel {
    fun register(username: String, password: String, confirmPassword: String) : Boolean {
        return UserRepository.register(username, password, confirmPassword)
    }
}