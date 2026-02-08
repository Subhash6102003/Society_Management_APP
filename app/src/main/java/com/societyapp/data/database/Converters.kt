package com.societyapp.data.database

import androidx.room.TypeConverter
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import com.societyapp.data.models.UserRole

class Converters {
    
    @TypeConverter
    fun fromStringList(value: List<String>): String {
        return Gson().toJson(value)
    }

    @TypeConverter
    fun toStringList(value: String): List<String> {
        return try {
            Gson().fromJson<ArrayList<String>>(value, object : TypeToken<ArrayList<String>>() {}.type) ?: arrayListOf()
        } catch (e: Exception) {
            arrayListOf()
        }
    }

    @TypeConverter
    fun fromUserRoleList(value: List<UserRole>): String {
        return Gson().toJson(value)
    }

    @TypeConverter
    fun toUserRoleList(value: String): List<UserRole> {
        return try {
            Gson().fromJson<ArrayList<UserRole>>(value, object : TypeToken<ArrayList<UserRole>>() {}.type) ?: arrayListOf()
        } catch (e: Exception) {
            arrayListOf()
        }
    }
}