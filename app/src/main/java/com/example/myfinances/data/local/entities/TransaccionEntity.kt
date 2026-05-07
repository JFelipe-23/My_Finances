package com.example.myfinances.data.local.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

// TransaccionEntity.kt
@Entity("transacciones")
data class TransaccionEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val descripcion: String,
    val monto: Double,
    val tipo: String,
    val categoria: String,
    val fecha: Long = System.currentTimeMillis()
)
