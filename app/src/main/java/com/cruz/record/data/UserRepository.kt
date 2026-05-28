package com.cruz.record.data

object UserRepository {
   private val users = mutableMapOf<String, String>()

    fun register(username: String, password: String,  confirmPassword: String) : Boolean {
        if(users.containsKey(username) || password!=confirmPassword) return false;
        users[username] = password
        return true;
    }

    fun login(username: String, password: String) : Boolean {
        return users[username] == password
    }
}