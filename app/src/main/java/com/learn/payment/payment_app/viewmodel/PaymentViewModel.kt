package com.learn.payment.payment_app.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.room.util.copy
import com.learn.payment.payment_app.data.model.PaymentRequest
import com.learn.payment.payment_app.data.model.PaymentResponse
import com.learn.payment.payment_app.data.remote.PaymentApi
import kotlinx.coroutines.launch

data class PaymentUiState(
    val amountInput: String = "",
    val currencyInput: String = "USD",
    val descriptionInput: String = "",
    val isLoading: Boolean = false,
    val lastPayment: PaymentResponse? = null,
    val error: String? = null
)

class PaymentViewModel : ViewModel() {

    var uiState by mutableStateOf(PaymentUiState())
        private set

    fun onAmountChange(value: String) {
        uiState = uiState.copy(amountInput = value)
    }

    fun onDescriptionChange(value: String) {
        uiState = uiState.copy(descriptionInput = value)
    }

    fun onCurrencyChange(value: String) {
        uiState = uiState.copy(currencyInput = value)
    }

    fun createPayment() {
        val amountLong = uiState.amountInput.toLongOrNull()
        if (amountLong == null) {
            uiState = uiState.copy(error = "Invalid amount")
            return
        }

        viewModelScope.launch {
            uiState = uiState.copy(isLoading = true, error = null)
            try {
                val request = PaymentRequest(
                    amount = amountLong,
                    currency = uiState.currencyInput,
                    description = uiState.descriptionInput
                )
                val response = PaymentApi.createPayment(request)
                uiState = uiState.copy(
                    isLoading = false,
                    lastPayment = response
                )
            } catch (e: Exception) {
                uiState = uiState.copy(
                    isLoading = false,
                    error = e.message ?: "Unknown error"
                )
            }
        }
    }
}
