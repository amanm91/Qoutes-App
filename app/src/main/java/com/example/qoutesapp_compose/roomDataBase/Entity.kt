package com.example.qoutesapp_compose.roomDataBase

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "FavoriteQoutess")
data class FavoriteQoutess (
    @PrimaryKey(autoGenerate = true)
    val id: Int=0,
    val qoutess : String,
    val author_name : String
){

}