package com.mertologue.fettahai.data.model

data class Surah(
    val id: Int, 
    val name: String, 
    val turkishName: String, 
    val arabicName: String, 
    val verses: Int, 
    val type: String,
    val arabicText: String,
    val turkishTranslation: String
)

data class DuaItem(
    val title: String, 
    val category: String,
    val arabicText: String,
    val pronunciation: String,
    val meaning: String
)
