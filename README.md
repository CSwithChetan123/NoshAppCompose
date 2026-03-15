# NoshApp Compose 🍳

A food discovery Android app built with Jetpack Compose that fetches real dish data from a REST API.
---

## Features
- 🔍 Search dishes by name or category
- 🍽️ Filter dishes by Dish & Ingredient categories
- 📦 Fetches real data from REST API
- 🔄 Category click → shows only matching dishes

---

## Tech Stack
| Tool | Purpose |
|------|---------|
| Jetpack Compose | UI |
| MVVM | Architecture |
| Retrofit | Network calls |
| Kotlin Serialization | JSON parsing |
| StateFlow | State management |
| Coil 3 | Image loading |
| Coroutines | Async operations |

---

## Architecture
```
UI (Composables)
    ↓ collectAsState()
ViewModel (HomeViewModel)
    ↓ StateFlow
Repository (DishRepository)
    ↓ suspend fun
Retrofit (DishApiService)
    ↓
REST API
```

---

## Getting Started
1. Clone the repo
```bash
git clone https://github.com/CSwithChetan123/NoshAppCompose.git
```
2. Open in Android Studio
3. Run on emulator or physical device (API 26+)

---

## API
Base URL: `https://fls8oe8xp7.execute-api.ap-south-1.amazonaws.com/dev/nosh-assignment`
