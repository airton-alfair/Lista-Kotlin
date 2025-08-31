package com.example.aula10

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.focusModifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.aula10.ui.theme.Aula10Theme
import kotlin.jvm.java
import kotlin.reflect.KClass


data class Contato(
    val id: Long,
    val nome: String,
    val email: String,
    val telefone: String
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {/* TODO */}
    }
}
@Preview(showBackground = true)
@Composable // se refere a componentes graficos
fun ContatosApp(){
    val contatos = remember { mutableStateListOf<Contato>() }
    var nome by remember { mutableStateOf("") } // cria estado mutavel e observavel
    var email by remember {mutableStateOf("")}
    var telefone by remember { mutableStateOf("")}
    val context = LocalContext.current

    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp), // modificar a aparencia, fillMaxSize ocupa todo espaco pai
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ){
        Row(verticalAlignment = Alignment.CenterVertically){ // row é o conteiner pai na vertical, basicamente uma linha
            OutlinedTextField( // entrada de dados
                value = nome,
                onValueChange = { nome = it}, // Lambdida para armazenar o nome
                label = {Text("Nome")}, // faz o texto flutar quando comeca a digitar
                singleLine = true, // permite apenas uma linha
                modifier = Modifier.weight(1f)
            )
            Spacer(Modifier.width(8.dp)) // Cria um espaço
            
            OutlinedTextField(
                value = email,
                onValueChange = { email = it },
                label = { Text("E-mail") },
                singleLine = true,
                modifier = Modifier.weight(1f)
            )

        }
         // linha 2 telefone
        OutlinedTextField(
            value = email,
            onValueChange = { email = it },
            label = { Text("Telefone") },
            singleLine = true,
            modifier = Modifier.fillMaxSize()
        )
        
        // botao para Adicionar
        Button(
            onClick = {
                val n = nome.trim() // trim retira os espaços em branco, mas aceita o espaco como caractere
                val e = email.trim()
                val t = telefone.trim()
                if (n.isEmpty() || e.isEmpty()){
                    Toast.makeText(context, "Nome e e-mail " + // toast exibe mensagem, makeText é o contexto, mensagem, duracao.
                            "são obrigatorios", Toast.LENGTH_SHORT).show()
                }else{
                    contatos.add(
                        Contato(
                            id = System.currentTimeMillis(), // retorna o tempo atual
                            nome = n, email = e, telefone = t
                        )
                    )
                    nome = ""; email = ""; telefone = ""
                }
            },

            enabled = nome.trim().isNotEmpty() && email.trim().isNotEmpty(),
            modifier = Modifier.fillMaxSize() // so vai habilitar o botao se tiver caracteres

        ) {
            Text("Adicionar contato")
        }

        // Lista de nomes
        LazyColumn (
            modifier = Modifier.fillMaxWidth().weight(1f),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ){
            items(contatos) { contato -> // items receve uma linsta
                ContactItem(
                    contato = contato,
                    onClick = {
                        val intent = Intent(context, DetailActivity::class.java).apply{
                            putExtra("name", contato.nome)
                            putExtra("email", contato.email)
                            putExtra("phone", contato.telefone)
                        }
                        context.startActivity(intent)

                    }
                )

            }
        }
        
    }
}

@Composable
fun ContactItem(
    contato: Contato,
    onClick: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxSize()
            .clickable(onClick = onClick)
            .padding(12.dp),
        verticalAlignment = Alignment.CenterVertically
    ){
        Text(text = contato.nome, modifier = Modifier.weight(1f))
    }

}


