package com.example.gptmoneyapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.gptmoneyapp.ui.theme.MoneyPilotTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MoneyPilotTheme {
                MoneyPilotApp()
            }
        }
    }
}

@Composable
fun MoneyPilotApp(vm: MoneyPilotViewModel = viewModel()) {
    val state by vm.uiState.collectAsStateWithLifecycle()

    Scaffold(
        topBar = {
            TopAppBar(title = { Text("MoneyPilot") })
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Card(modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("Sold curent", style = MaterialTheme.typography.titleMedium)
                    Text(
                        text = "${state.balance} RON",
                        style = MaterialTheme.typography.headlineMedium
                    )
                    Text(
                        text = if (state.isPremium) "Cont Premium activ" else "Cont Free (cu reclame)",
                        style = MaterialTheme.typography.bodyMedium
                    )
                }
            }

            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Button(onClick = { vm.addIncome() }) {
                    Text("+ Venit")
                }
                Button(onClick = { vm.addExpense() }) {
                    Text("- Cheltuiala")
                }
                Button(onClick = { vm.togglePremium() }) {
                    Text(if (state.isPremium) "Dezactiveaza Premium" else "Upgrade Premium")
                }
            }

            if (!state.isPremium) {
                Card(modifier = Modifier.fillMaxWidth()) {
                    Text(
                        text = "[Slot reclama AdMob - activ doar pe Free]",
                        modifier = Modifier.padding(16.dp),
                        style = MaterialTheme.typography.bodyMedium
                    )
                }
            }

            Text("Tranzactii", style = MaterialTheme.typography.titleMedium)
            LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                items(state.transactions) { transaction ->
                    Card(modifier = Modifier.fillMaxWidth()) {
                        Row(modifier = Modifier.padding(12.dp)) {
                            Text(
                                text = transaction.label,
                                modifier = Modifier.weight(1f)
                            )
                            Text(text = "${transaction.amount} RON")
                        }
                    }
                }
            }
        }
    }
}
