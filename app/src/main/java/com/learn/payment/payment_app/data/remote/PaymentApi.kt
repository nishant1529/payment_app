package com.learn.payment.payment_app.data.remote

import com.learn.payment.payment_app.data.model.PaymentRequest
import com.learn.payment.payment_app.data.model.PaymentResponse
import io.ktor.client.HttpClient
import io.ktor.client.engine.okhttp.OkHttp
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.request.post
import io.ktor.client.request.get
import io.ktor.client.request.setBody
import io.ktor.client.call.body
import io.ktor.http.ContentType
import io.ktor.http.contentType
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json

object PaymentApi {

    private val client = HttpClient(OkHttp) {
        install(ContentNegotiation) {
            json(
                Json {
                    prettyPrint = true
                    ignoreUnknownKeys = true
                    isLenient = true
                }
            )
        }
    }

    private const val BASE_URL = "https://azure-payment.azurewebsites.net"

    suspend fun createPayment(request: PaymentRequest): PaymentResponse {
        return client.post("$BASE_URL/payments") {
            contentType(ContentType.Application.Json)
            setBody(request)
        }.body()
    }

    suspend fun getPayment(id: String): PaymentResponse {
        return client.get("$BASE_URL/payments/$id").body()
    }
}
