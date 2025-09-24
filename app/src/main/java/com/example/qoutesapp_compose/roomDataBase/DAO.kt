package com.example.qoutesapp_compose.roomDataBase

import androidx.annotation.RequiresPermission
import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update

@Dao
interface FavoriteQouteDao{

    @Insert
    fun insert(qoute : FavoriteQoutess)

    @Update
    fun update(qoute: FavoriteQoutess)

    @Delete
    fun delete(qoute: FavoriteQoutess)

    @Query("Select * from FavoriteQoutess")
    fun getAll(): List<FavoriteQoutess>

    @Query("Select Exists(Select 1 from FavoriteQoutess where id= :id)")
    fun isFavouriteQ(id : Int) : Boolean
}