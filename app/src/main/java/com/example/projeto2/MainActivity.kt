package com.example.projeto2


import android.annotation.SuppressLint
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.projeto2.ui.theme.Projeto2Theme


class MainActivity : ComponentActivity() {
    @OptIn(ExperimentalMaterial3Api::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Projeto2Theme {
                Scaffold(modifier = Modifier.fillMaxSize(), topBar = {
                    TopAppBar(title = { Text("ChatUI — Projeto2") })
                }) { innerPadding ->
                    ChatUIScreen(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}


@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@Composable
fun ChatUIScreen(modifier: Modifier = Modifier) {
    val messages = remember { mutableStateListOf("Olá!", "Como vai?", "Tudo certo — desenvolvendo Compose") }
    var input by remember { mutableStateOf("") }


    Scaffold(modifier = modifier) {
        LazyColumn(modifier = Modifier.padding(12.dp)) {
            items(messages) { m -> Text(m, style = MaterialTheme.typography.bodyLarge, modifier = Modifier.padding(6.dp)) }
        }
// Campo simples para enviar mensagem (UI only)
        TextField(value = input, onValueChange = { input = it }, modifier = Modifier.padding(12.dp))
        Button(onClick = { if (input.isNotBlank()) { messages.add(input); input = "" } }, modifier = Modifier.padding(12.dp)) { Text("Enviar") }
    }
}


@Preview(showBackground = true)
@Composable
fun ChatPreview() {
    Projeto2Theme { ChatUIScreen() }
}