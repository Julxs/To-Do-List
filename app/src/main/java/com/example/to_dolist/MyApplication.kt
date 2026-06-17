package com.example.to_dolist

import android.app.Application
import android.content.Context
import android.content.SharedPreferences
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

class MyApplication : Application() {

    companion object {
        lateinit var instance: MyApplication

        fun getTasks(): MutableList<Task> {
            val prefs = instance.getPrefs()
            val json = prefs.getString("tasks", null) ?: return mutableListOf()
            val type = object : TypeToken<MutableList<Task>>() {}.type
            return Gson().fromJson(json, type)
        }

        fun saveTasks(tasks: List<Task>) {
            val prefs = instance.getPrefs()
            val json = Gson().toJson(tasks)
            prefs.edit().putString("tasks", json).apply()
        }
    }

    override fun onCreate() {
        super.onCreate()
        instance = this
    }

    private fun getPrefs(): SharedPreferences {
        return getSharedPreferences("todo_prefs", Context.MODE_PRIVATE)
    }
}