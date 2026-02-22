package com.learn.payment.payment_app.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.learn.payment.payment_app.viewmodel.PaymentViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PaymentScreen(viewModel: PaymentViewModel = androidx.lifecycle.viewmodel.compose.viewModel()) {
    val state = viewModel.uiState

    Scaffold(
        topBar = {
            TopAppBar(title = { Text("Payment App") })
        }
    ) { padding ->
        Column (
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
                .fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            OutlinedTextField(
                value = state.amountInput,
                onValueChange = viewModel::onAmountChange,
                label = { Text("Amount (cents)") },
                modifier = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = state.currencyInput,
                onValueChange = viewModel::onCurrencyChange,
                label = { Text("Currency") },
                modifier = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = state.descriptionInput,
                onValueChange = viewModel::onDescriptionChange,
                label = { Text("Description") },
                modifier = Modifier.fillMaxWidth()
            )

            Button(
                onClick = { viewModel.createPayment() },
                enabled = !state.isLoading,
                modifier = Modifier.fillMaxWidth()
            ) {
                if (state.isLoading) {
                    CircularProgressIndicator(
                        modifier = Modifier.size(18.dp),
                        strokeWidth = 2.dp
                    )
                } else {
                    Text("Create Payment")
                }
            }

            state.error?.let {
                Text(text = it, color = Color.Red)
            }

            state.lastPayment?.let { payment ->
                Divider()
                Text("Last payment:")
                Text("ID: ${payment.id}")
                Text("Status: ${payment.status}")
                Text("Amount: ${payment.amount} ${payment.currency}")
            }
        }
    }
}
