package com.example.myfinances

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myfinances.data.local.entities.TransaccionEntity
import com.example.myfinances.data.repository.TransaccionRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.util.Calendar

data class DashboardState(
    val totalIngresos: Double = 0.0,
    val totalEgresos: Double = 0.0,
    val balance: Double = 0.0,
    val chartData: List<Pair<String, Float>> = emptyList()
)

@HiltViewModel
class FinanzasViewModel @Inject constructor(
    private val repo: TransaccionRepository
) : ViewModel() {

    val transacciones = repo.getAll().stateIn(
        viewModelScope,
        SharingStarted.WhileSubscribed(5000),
        emptyList()
    )

    val dashboardState = transacciones.map { lista ->
        val ingresos = lista.filter { it.tipo == "INGRESO" }.sumOf { it.monto }
        val egresos = lista.filter { it.tipo == "EGRESO" }.sumOf { it.monto }
        
        // Datos para la gráfica (últimos 7 días por ejemplo)
        val chartData = lista.groupBy { 
            val cal = Calendar.getInstance()
            cal.timeInMillis = it.fecha
            "${cal.get(Calendar.DAY_OF_MONTH)}/${cal.get(Calendar.MONTH) + 1}"
        }.mapValues { entry -> 
            entry.value.sumOf { if (it.tipo == "EGRESO") it.monto else 0.0 }.toFloat()
        }.toList().takeLast(7).map { it.first to it.second }

        DashboardState(
            totalIngresos = ingresos,
            totalEgresos = egresos,
            balance = ingresos - egresos,
            chartData = chartData
        )
    }.stateIn(
        viewModelScope,
        SharingStarted.WhileSubscribed(5000),
        DashboardState()
    )

    fun addTransaccion(descripcion: String, monto: Double, categoria: String = "General") {
        val tipo = if (monto >= 0) "INGRESO" else "EGRESO"
        val entity = TransaccionEntity(
            descripcion = descripcion,
            monto = Math.abs(monto),
            tipo = tipo,
            categoria = categoria,
            fecha = System.currentTimeMillis()
        )
        viewModelScope.launch {
            repo.insert(entity)
        }
    }
}
