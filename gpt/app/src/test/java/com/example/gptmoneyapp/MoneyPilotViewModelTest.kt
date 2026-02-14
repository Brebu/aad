package com.example.gptmoneyapp

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class MoneyPilotViewModelTest {
    @Test
    fun addIncomeAndExpense_updatesBalance() {
        val vm = MoneyPilotViewModel()

        vm.addIncome()
        vm.addExpense()

        assertEquals(70, vm.uiState.value.balance)
        assertEquals(2, vm.uiState.value.transactions.size)
    }

    @Test
    fun togglePremium_switchesFlag() {
        val vm = MoneyPilotViewModel()

        vm.togglePremium()

        assertTrue(vm.uiState.value.isPremium)
    }
}
