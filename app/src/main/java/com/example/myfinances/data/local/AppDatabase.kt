package com.example.myfinances.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.myfinances.data.local.dao.TransaccionDao
import com.example.myfinances.data.local.entities.TransaccionEntity

@Database(entities = [TransaccionEntity::class], version = 1, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {
    abstract fun transaccionDao(): TransaccionDao
}
