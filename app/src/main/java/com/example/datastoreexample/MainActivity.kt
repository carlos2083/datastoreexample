package com.example.datastoreexample

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.datastoreexample.data.datastore.CustomDataStore
import com.example.datastoreexample.ui.theme.DataStoreExampleTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            DataStoreExampleTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    // Obtenemos el contexto actual
                    val context = LocalContext.current

                    // Creamos la instancia de CustomDataStore
                    val dataStore = CustomDataStore(context)

                    // Creamos el ViewModel usando la Factory
                    val viewModel: MainViewModel = viewModel(
                        factory = MainViewModelFactory(dataStore)
                    )

                    // Pasamos el ViewModel a nuestra pantalla principal
                    DataStoreScreen(viewModel)
                }
            }
        }
    }
}
@Composable
fun DataStoreScreen(viewModel: MainViewModel) {
    // Recolectamos los StateFlows como estado de Compose
    val currentName by viewModel.currentName.collectAsState()
    val currentCounter by viewModel.currentCounter.collectAsState()

    var textState by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(32.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(text = "El nombre guardado es:", style = MaterialTheme.typography.titleLarge)
        Text(text = currentName, style = MaterialTheme.typography.headlineMedium)

        Spacer(modifier = Modifier.height(32.dp))

        OutlinedTextField(
            value = textState,
            onValueChange = { textState = it },
            label = { Text("Nuevo nombre") }
        )

        Button(onClick = { viewModel.saveName(textState) }) {
            Text("Guardar nombre")
        }

        Spacer(modifier = Modifier.height(48.dp))

        Text(text = "Contador actual: $currentCounter", style = MaterialTheme.typography.titleLarge)

        Button(onClick = { viewModel.incrementCounter() }) {
            Text("Incrementar contador")
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    DataStoreExampleTheme {
        Greeting("Android")
    }
}