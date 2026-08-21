# Pokedroid - Android

[![Kotlin](https://img.shields.io/badge/Kotlin-2.2.10-purple.svg?style=flat&logo=kotlin)](https://kotlinlang.org)
[![Android SDK](https://img.shields.io/badge/CompileSDK-35-green.svg?style=flat&logo=android)](https://developer.android.com)
[![Hilt](https://img.shields.io/badge/Dagger--Hilt-2.55-yellow.svg?style=flat)](https://dagger.dev/hilt/)
[![Retrofit](https://img.shields.io/badge/Retrofit-2.9.0-blue.svg?style=flat)](https://square.github.io/retrofit/)

Welcome to **Pokedroid**, an Android native demonstration application designed to show the evolution of clean architecture, dependency injection, and modern UI implementation using Jetpack Compose. 

This repository serves as the companion codebase for a series of technical articles published on Medium: **"Un cuento de dos tecnologías: Android && Flutter; la misma aplicación"** written by [Alejandro Rodríguez S. (@Al3jodroid)](https://medium.com/@al3jodroid). You can find the full list of related articles detailing this comparison and implementation in this [Medium List](https://medium.com/@al3jodroid/list/android-flutter-c7512585c5d5).

> [!NOTE]
> **Language Context:** While the supporting Medium articles are written in **Spanish** to explain architectural and framework-level concepts, the codebase itself is written entirely in **English** (class names, methods, variables, and documentation) to align with industry best practices. The user interface supports localization for both English and Spanish.


## 🛠️ Architecture & Package Structure

The project follows clean architecture principles to segregate concerns, making the codebase highly testable and decoupled:

```
lab.al3jodroid.pokedroid/
│
├── client/
│   └── api/                # Network service definitions (Retrofit) & generic API contracts
│       ├── PokemonApi.kt          # Generic API interface returning Kotlin Results
│       ├── PokemonRetrofitApi.kt  # Concrete Retrofit implementation
│       └── PokemonService.kt      # Retrofit endpoints definition
│
├── common/
│   ├── app/                # Application class configuration
│   └── di/                 # Dagger Hilt modules (ClientModule, InteractorModule)
│
├── interactor/             # Business Logic Layer (UseCases & Interactors)
│   ├── PokemonUseCase.kt   # Business rules contract interface
│   ├── PokemonInteractor.kt# Orchestrator implementing the UseCase
│   └── Utils.kt            # Decoupled utility formatting helper functions
│
├── model/                  # Data models
│   ├── data/               # Pure domain models (decoupled from network)
│   ├── dto/                # Data Transfer Objects (matching API structure)
│   └── mapper/             # Mapper extension functions (DTO -> Domain)
│
├── repository/             # Data Access Layer
│   ├── PokemonRepository.kt   # Repository interface contract
│   └── PokemonRepositoryImpl.kt# Concrete Repository retrieving API data and applying base mapping
│
└── ui/                     # UI Presentation Layer (Compose, ViewModel, Theme)
    ├── components/         # Reusable Compose screens (LoadingScreen, ErrorScreen, PokemonCard)
    ├── state/              # Sealed UI State wrappers
    ├── theme/              # Typography, Color palettes (supporting dark/light themes), and Theme setup
    ├── HomeScreen.kt       # Primary layout containing the scaffold, top bar, and main transitions
    └── PokemonViewModel.kt # ViewModel managing state streams and triggers
```

---

## 🚀 Key Technologies & Libraries

*   **Jetpack Compose**: Declarative UI paradigm.
*   **Kotlin Coroutines & Flow**: Used to model reactive data streams (`StateFlow`) and execute background requests asynchronously.
*   **Dagger Hilt**: Standardized dependency injection container.
*   **Retrofit & OkHttp**: Networking library for executing HTTP requests.
*   **Gson**: JSON serialization and deserialization.
*   **Coil 3.0**: Lightweight, Kotlin-first image loading library for Composable image rendering.

---

## 🕹️ Features

1.  **Sequential Mode**: Fetches and displays Pokémon in chronological order (starting from Bulbasaur).
2.  **Random Mode**: Toggled via a TopBar switch, fetches a random Pokémon from the first generation (strictly IDs 1 to 151).
3.  **Dynamic Theming**: Custom modern colors matching the Material 3 design system.
4.  **Graceful Error & Loading Handling**: Complete state machine wrapping API outcomes to present full-screen loaders or descriptive error retry cards.
5.  **Clean Separation of Concerns**: Pure network entities (DTOs) never escape the repository. UI classes interact strictly with domain representations (`PokemonInfo`).

---

## 💻 How to Run the App

1.  Clone the repository:
    ```bash
    git clone https://github.com/Al3jodroid/pokemon-android.git
    ```
2.  Open the project in **Android Studio** (Koala or newer recommended).
3.  Ensure your system has **JDK 17** configured.
4.  Sync Gradle dependencies.
5.  Run the application on an emulator or physical device running **Android API Level 29 (Android 10) or higher**.
