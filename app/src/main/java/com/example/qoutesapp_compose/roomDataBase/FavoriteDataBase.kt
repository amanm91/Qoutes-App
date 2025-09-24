package com.example.qoutesapp_compose.roomDataBase

import android.content.Context
import androidx.room.Database
import androidx.room.Entity
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(entities = [FavoriteQoutess::class], version = 1)
abstract class FavoriteDataBase : RoomDatabase() {
    abstract fun FavoriteQouteDao(): FavoriteQouteDao

    companion object {
        private var INSTANCE: FavoriteDataBase? = null

        fun getDatabase(context: Context): FavoriteDataBase {
            if (INSTANCE == null) {
                INSTANCE = Room.databaseBuilder(
                    context.applicationContext,
                    FavoriteDataBase::class.java,
                    "FQoute"
                )
                    .allowMainThreadQueries()
                    .build()
            }
            return INSTANCE!!
        }
    }
}