import android.R.attr.onClick
import android.os.Bundle
import android.widget.Space
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.savedinstancestate.savedInstanceState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

class DetailActivity : ComponentActivity(){ // herdando
    override fun onCreate(savedInstanceState: Bundle?){
        super.onCreate(savedInstanceState)

        val name = intent.getStringExtra("name") ?: "(sem nome)"
        val email = intent.getStringExtra("email") ?: "(sem e-mail)"
        val phone = intent.getStringExtra("phone") ?: "(sem telefone)"

        setContent{
            ContactDetailScreen(
                name = name,
                email = email,
                phone = phone,
                onBack = { finish()} // encerra a tividade e volta para a tela anterior
            )
        }
    }
}

@Composable
fun ContactDetailScreen(
    name: String,
    email: String,
    phone : String,
    onBack: () -> Unit
){
    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
        horizontalAlignment = Alignment.Start
    ){
        Text(text = "Detalhes do Contato")
        Spacer(Modifier.height(8.dp))
        Text("Nome: $name")
        Text("E-mail: $email")
        Text("Telefone: $phone")
        Spacer(Modifier.height(16.dp))
        Button(onClick = onBack) { Text("Voltar")}
    }
}