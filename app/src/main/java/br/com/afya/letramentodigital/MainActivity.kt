package br.com.afya.letramentodigital

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.compose.*

data class Lesson(val id: Int, val title: String, val description: String, val steps: List<String>)

private val lessons = listOf(
    Lesson(1, "Pix falso", "Aprenda a desconfiar de comprovantes e pedidos urgentes.",
        listOf("Confira o dinheiro diretamente no aplicativo do banco.", "Não confie apenas em imagem de comprovante.", "Nunca informe senha ou código recebido por SMS.", "Em caso de dúvida, confirme com a pessoa por outro canal.")),
    Lesson(2, "Boleto adulterado", "Confira os dados antes de pagar qualquer boleto.",
        listOf("Confira o beneficiário e o CNPJ/CPF exibidos pelo banco.", "Desconfie de boletos recebidos por mensagens inesperadas.", "Compare o valor e o vencimento com a cobrança original.", "Se houver divergência, não pague e procure a instituição.")),
    Lesson(3, "WhatsApp clonado", "Proteja sua conta e evite compartilhar códigos.",
        listOf("Ative a confirmação em duas etapas.", "Nunca compartilhe o código de registro recebido por SMS.", "Desconfie de pedidos de dinheiro, mesmo de conhecidos.", "Ligue para a pessoa usando um número já conhecido.")),
    Lesson(4, "Links suspeitos", "Identifique mensagens que tentam roubar seus dados.",
        listOf("Não clique em links com promessas ou ameaças urgentes.", "Confira cuidadosamente o endereço do site.", "Não baixe aplicativos enviados por desconhecidos.", "Acesse serviços digitando o endereço oficial no navegador."))
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { MaterialTheme { DigitalApp() } }
    }
}

@Composable
fun DigitalApp() {
    val nav = rememberNavController()
    Scaffold(
        topBar = { TopAppBar(title = { Text("Aprenda a se proteger", fontWeight = FontWeight.Bold) }) },
        bottomBar = {
            NavigationBar {
                NavigationBarItem(selected = nav.currentBackStackEntryAsState().value?.destination?.route == "home",
                    onClick = { nav.navigate("home") { popUpTo("home") { inclusive = true } } },
                    icon = { Text("⌂", fontSize = 22.sp) }, label = { Text("Início") })
                NavigationBarItem(selected = nav.currentBackStackEntryAsState().value?.destination?.route == "lessons",
                    onClick = { nav.navigate("lessons") }, icon = { Text("✓", fontSize = 22.sp) }, label = { Text("Aprender") })
            }
        }
    ) { padding ->
        NavHost(navController = nav, startDestination = "home", modifier = Modifier.padding(padding)) {
            composable("home") {
                Column(Modifier.fillMaxSize().padding(20.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
                    Text("Olá! Seja bem-vindo(a).", fontSize = 26.sp, fontWeight = FontWeight.Bold)
                    Text("Aprenda, passo a passo, a reconhecer golpes e usar a internet com mais segurança.", fontSize = 19.sp)
                    Button(onClick = { nav.navigate("lessons") }, modifier = Modifier.fillMaxWidth().height(58.dp)) {
                        Text("COMEÇAR A APRENDER", fontSize = 18.sp)
                    }
                    Text("Dica importante", fontWeight = FontWeight.Bold, fontSize = 20.sp)
                    Text("Nunca compartilhe senhas ou códigos recebidos por mensagem. Na dúvida, pare e peça ajuda.", fontSize = 18.sp)
                }
            }
            composable("lessons") {
                LazyColumn(Modifier.fillMaxSize().padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    item { Text("Tutoriais de segurança", fontSize = 25.sp, fontWeight = FontWeight.Bold) }
                    items(lessons) { lesson ->
                        Card(Modifier.fillMaxWidth(), onClick = { nav.navigate("lesson/${lesson.id}") }) {
                            Column(Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                Text(lesson.title, fontSize = 21.sp, fontWeight = FontWeight.Bold)
                                Text(lesson.description, fontSize = 17.sp)
                                Text("TOQUE PARA ABRIR", color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold)
                            }
                        }
                    }
                }
            }
            composable("lesson/{id}") { entry ->
                val id = entry.arguments?.getString("id")?.toIntOrNull()
                val lesson = lessons.firstOrNull { it.id == id }
                Column(Modifier.fillMaxSize().padding(20.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
                    Text(lesson?.title ?: "Tutorial", fontSize = 26.sp, fontWeight = FontWeight.Bold)
                    Text(lesson?.description ?: "", fontSize = 18.sp)
                    lesson?.steps?.forEachIndexed { index, step ->
                        Text("${index + 1}. $step", fontSize = 18.sp)
                    }
                    var showDialog by remember { mutableStateOf(false) }
                    Button(onClick = { showDialog = true }, modifier = Modifier.fillMaxWidth()) {
                        Text("Concluir tutorial", fontSize = 18.sp)
                    }
                    if (showDialog) AlertDialog(
                        onDismissRequest = { showDialog = false },
                        title = { Text("Tutorial concluído") },
                        text = { Text("Você revisou as orientações deste tema.") },
                        confirmButton = { TextButton(onClick = { showDialog = false }) { Text("OK") } }
                    )
                }
            }
        }
    }
}
