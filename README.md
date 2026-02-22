# payment-app

A Jetpack Compose Android app for creating and retrieving payments using a Kotlin Azure Functions backend.  
This project demonstrates modern Android development with Kotlin, Compose, Retrofit, and MVVM architecture.

---

## 🚀 Features

- 100% Kotlin
- Jetpack Compose UI
- MVVM architecture (ViewModel + Repository + UI)
- Retrofit + OkHttp networking
- Clean separation of data, UI, and business logic
- Simple payment creation + retrieval flow
- Works with the `kotlin-azure-functions-payments` backend

---

## 📂 Project Structure
payment-app/  
│  
├── data/  
│   ├── model/        # Request & response models  
│   └── remote/       # Retrofit API client  
│  
├── ui/  
│   ├── screens/      # Compose screens (PaymentScreen)  
│   └── theme/        # Colors, typography, shapes  
│  
├── viewmodel/  
│   └── PaymentViewModel.kt  
│  
└── MainActivity.kt   # App entry point  

---

## 🧱 Architecture

This app uses a lightweight MVVM structure:

- **UI Layer (Compose)**  
  Displays the payment form and results.

- **ViewModel**  
  Holds UI state, triggers API calls, exposes success/error states.

- **Repository (inside data/remote)**  
  Calls the Azure backend using Retrofit.

This keeps the code clean, testable, and easy to extend.

---

## 📡 API Integration

The app communicates with the Kotlin Azure Functions backend.

### POST `/api/payments`

---
#### Request Body
```json
{
  "amount": 120,
  "currency": "GBP",
  "description": "Annual Fees"
}

```

#### Response
```json
{
  "id": "generated-id",
  "status": "SUCCESS",
  "amount": 120,
  "currency": "GBP"
}
```
---

## 📄 Libraries
- Jetpack Compose
- Retrofit (HTTP client)
- OkHttp (network layer)
- Gson (JSON serialization)
- AndroidX Lifecycle
- Kotlin Coroutines

---

### Backend App
<a href="https://github.com/nishant1529/kotlin-azure-functions-payments">Bankend App (kotlin-azure-functions-payments)</a>

