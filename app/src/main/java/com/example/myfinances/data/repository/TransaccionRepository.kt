package com.example.myfinances.data.repository

import com.example.myfinances.data.local.dao.TransaccionDao
import com.example.myfinances.data.local.entities.TransaccionEntity
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class TransaccionRepository @Inject constructor(
    private val transaccionDao: TransaccionDao
) {
    fun getAll(): Flow<List<TransaccionEntity>> = transaccionDao.getAll()

    suspend fun insert(transaccion: TransaccionEntity) {
        transaccionDao.insertar(transaccion)
    }

    suspend fun delete(transaccion: TransaccionEntity) {
        transaccionDao.eliminar(transaccion)
    }
}
