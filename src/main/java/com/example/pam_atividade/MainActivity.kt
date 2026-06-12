package com.example.pam_atividade

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.pam_atividade.ui.theme.PAM_AtividadeTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PAM_AtividadeTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    FormularioExemplo(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun FormularioExemplo(modifier: Modifier = Modifier) {
    // Estados independentes para cada campo de texto
    var nomeUsuario by remember { mutableStateOf("") }
    var rmUsuario by remember { mutableStateOf("") }

    // Column organiza os elementos verticalmente
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp), // Margem nas bordas da tela
        verticalArrangement = Arrangement.spacedBy(16.dp) // Espaço de 16dp entre os campos
    ) {
        // Campo de Texto - Nome
        OutlinedTextField(
            value = nomeUsuario,
            onValueChange = { novoTexto -> nomeUsuario = novoTexto },
            label = { Text("Digite seu nome") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth() // Ocupa toda a largura disponível
        )

        // Campo de Texto - RM
        OutlinedTextField(
            value = rmUsuario,
            onValueChange = { novoTexto -> rmUsuario = novoTexto },
            label = { Text("Digite seu RM") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    PAM_AtividadeTheme {
        FormularioExemplo()
    }
}
