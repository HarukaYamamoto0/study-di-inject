# DIInject

This is a study project about Dependency Injection (DI) in Android, developed to understand the fundamental concepts behind frameworks like Koin.

## 📺 Credits

This project was developed following the video:
**[Injeção de Dependência na mão, estilo Koin - Android (Kotlin)](https://www.youtube.com/watch?v=5SaFMxe3Sso)** by **Douglas Motta**.

## 🛠️ Technologies and Concepts

- **Kotlin**: The project's base language.
- **Kotlin Reflection**: Used to instantiate classes and inject dependencies automatically via constructor.
- **Jetpack Compose**: Android's reactive UI toolkit.
- **Android ViewModel**: State and lifecycle management.
- **Custom DI (Koinish)**: A simplified implementation of a dependency container.

## 📦 Project Structure

The project is modularized to separate the library logic from the application:

- **`koinish`**: The "core" of the DI library. Implements the `Container`, `Provider`, and module registration logic.
- **`di-inject-android`**: Android support module, facilitating DI usage with ViewModels in Jetpack Compose through the `viewModelInject()` function.
- **`app`**: Main module that demonstrates the library's usage in practice.

## 🚀 Usage Examples

### Defining Modules
In `MainActivity` (or an Application class), you register your dependencies:

```kotlin
module<Logger>(isSingleton = true) {
    ConsoleLogger()
}

module<Repository> {
    inject() // Automatically resolves dependencies
}

module<MainViewModel> {
    inject()
}
```

### Constructor Injection
Use the `@Inject` annotation to signal which constructors should be resolved by the library:

```kotlin
class MainViewModel @Inject constructor(
    private val repository: Repository
) : ViewModel() {
    // ...
}
```

### Usage in Compose
Simple integration with ViewModels:

```kotlin
@Composable
fun HomeScreen() {
    val viewModel = viewModelInject<MainViewModel>()
    // ...
}
```

---
Project created for educational purposes.
