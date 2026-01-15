# 📱 Android DataStore Example

Este proyecto es una guía práctica para implementar **Jetpack DataStore** en Android. DataStore es una solución de almacenamiento de datos robusta que utiliza Coroutines y Flow para almacenar datos de forma asíncrona, consistente y transaccional.

---

## 🛠️ Tecnologías utilizadas

* **Kotlin**
* **Jetpack DataStore (Preferences)** - Almacenamiento de pares clave-valor.
* **Coroutines & Flow** - Para el manejo de datos asíncronos.
* **Jetpack Compose** - Interfaz de usuario moderna.

---

## 📦 Configuración del Proyecto

Añade la siguiente dependencia en tu archivo `build.gradle.kts` (Module: app):

```kotlin
dependencies {
    implementation("androidx.datastore:datastore-preferences:1.0.0")
    implementation("androidx.lifecycle:lifecycle-runtime-ktx:2.6.2")
}
