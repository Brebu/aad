package com.example.gptmoneyapp

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update

data class TransactionItem(val label: String, val amount: Int)

data class MoneyPilotUiState(
    val balance: Int = 0,
    val isPremium: Boolean = false,
    val transactions: List<TransactionItem> = emptyList()
)

class MoneyPilotViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(MoneyPilotUiState())
    val uiState: StateFlow<MoneyPilotUiState> = _uiState

    fun addIncome() {
        _uiState.update { current ->
            val amount = 150
            current.copy(
                balance = current.balance + amount,
                transactions = listOf(TransactionItem("Venit freelance", amount)) + current.transactions
            )
        }
    }

    fun addExpense() {
        _uiState.update { current ->
            val amount = -80
            current.copy(
                balance = current.balance + amount,
                transactions = listOf(TransactionItem("Cheltuiala utilitati", amount)) + current.transactions
            )
        }
    }

    fun togglePremium() {
        _uiState.update { it.copy(isPremium = !it.isPremium) }
    }
}
