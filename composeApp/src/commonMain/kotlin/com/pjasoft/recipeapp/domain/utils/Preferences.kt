package com.pjasoft.recipeapp.domain.utils

import com.russhwolf.settings.Settings

object Preferences {
    private val setting = Settings()

    fun saveUserId(userId: Int){
        setting.putInt("userId", userId)
    }

    fun saveIsLogged(isLogged : Boolean){
        setting.putBoolean("isLogged", isLogged)
    }

    fun getIsLogged() : Boolean{
        return setting.getBoolean("isLogged", false)
    }

    fun getUserId() : Int{
        return setting.getInt("userId", 0)
    }

    fun clearSettings(){
        setting.clear()
    }
}