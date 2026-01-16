package com.example.datastoreexample

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.datastoreexample.data.datastore.CustomDataStore
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class MainViewModel(private val dataStore: CustomDataStore) : ViewModel() {

    // --- Lectura de Datos ---
    // Exponemos los Flows de DataStore como StateFlow para que la UI los observe.
    // El valor se compartirá y se mantendrá incluso si la UI se recompone.

    // Lee el nombre (String)
    val currentName: StateFlow<String> = dataStore.readName()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000), // Inicia cuando hay un suscriptor
            initialValue = "" // Valor inicial mientras se carga el dato
        )

    // Lee el contador (Int)
    val currentCounter: StateFlow<Int> = dataStore.counterFlow()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = 0
        )

    // --- Escritura de Datos ---

    /**
     * Llama a la función suspendida de DataStore para guardar el nombre.
     * Se usa viewModelScope para lanzar la corrutina.
     */
    fun saveName(name: String) {
        viewModelScope.launch {
            dataStore.saveName(name)
        }
    }

    /**
     * Llama a la función para incrementar el contador.
     */
    fun incrementCounter() {
        viewModelScope.launch {
            dataStore.incrementCounter()
        }
    }
}
