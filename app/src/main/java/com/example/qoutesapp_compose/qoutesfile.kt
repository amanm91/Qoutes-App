package com.example.qoutesapp_compose

import android.content.Context
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

fun loadQoutes(context: Context): List<QuoteData>{
val json=context.assets.open("qoutesList.json")
    .bufferedReader()
    .use { it.readText() }
    val type=object : TypeToken<List<QuoteData>>(){}.type
    return Gson().fromJson(json,type)
}