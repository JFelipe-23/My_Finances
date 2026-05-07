package com.example.myfinances.di

import android.content.Context
import androidx.room.Room
import com.example.myfinances.data.local.AppDatabase
import com.example.myfinances.data.local.dao.TransaccionDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): AppDatabase {
        return Room.databaseBuilder(
            context,
            AppDatabase::class.java,
            "finanzas_db"
        ).build()
    }

    @Provides
    fun provideTransaccionDao(db: AppDatabase): TransaccionDao {
        return db.transaccionDao()
    }
}
