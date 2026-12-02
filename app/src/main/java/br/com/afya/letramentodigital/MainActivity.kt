package br.com.afya.letramentodigital

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Book
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import br.com.afya.letramentodigital.data.local.AppDatabase
import br.com.afya.letramentodigital.data.remote.TipApi
import br.com.afya.letramentodigital.data.repository.LearningRepository
import br.com.afya.letramentodigital.datastore.UserPreferences
import br.com.afya.letramentodigital.viewmodel.LearningViewModel
import br.com.afya.letramentodigital.viewmodel.RemoteUiState

private data class Lesson(val id: Int, val title: String, val description: String, val steps: List<String>)
private val lessons = listOf(
    Lesson(1, "Pix falso", "Aprenda a desconfiar de comprovantes e pedidos urgentes.", listOf("Confira o dinheiro diretamente no aplicativo do banco.", "Não confie apenas em imagem de comprovante.", "Nunca informe senha ou código recebido por SMS.", "Em caso de dúvida, confirme com a pessoa por outro canal.")),
    Lesson(2, "Boleto adulterado", "Confira os dados antes de pagar qualquer boleto.", listOf("Confira o beneficiário e o CNPJ/CPF exibidos pelo banco.", "Desconfie de boletos recebidos por mensagens inesperadas.", "Compare o valor e o vencimento com a cobrança original.", "Se houver divergência, não pague e procure a instituição.")),
    Lesson(3, "WhatsApp clonado", "Proteja sua conta e evite compartilhar códigos.", listOf("Ative a confirmação em duas etapas.", "Nunca compartilhe o código de registro recebido por SMS.", "Desconfie de pedidos de dinheiro, mesmo de conhecidos.", "Ligue para a pessoa usando um número já conhecido.")),
    Lesson(4, "Links suspeitos", "Identifique mensagens que tentam roubar seus dados.", listOf("Não clique em links com promessas ou ameaças urgentes.", "Confira cuidadosamente o endereço do site.", "Não baixe aplicativos enviados por desconhecidos.", "Acesse serviços digitando o endereço oficial no navegador.")),
    Lesson(5, "Falso suporte bancário", "Saiba identificar contatos que fingem ser do banco.", listOf("Bancos não pedem sua senha completa por telefone.", "Não instale aplicativos de acesso remoto a pedido de desconhecidos.", "Desligue e ligue para o número oficial do banco.", "Nunca transfira dinheiro para uma suposta conta segura."))
)

class MainActivity : ComponentActivity() {
    private val viewModel: LearningViewModel by viewModels {
        val database = AppDatabase.getInstance(applicationContext)
        val repository = LearningRepository(database.lessonRecordDao(), TipApi.create())
        val preferences = UserPreferences(applicationContext)
        object : ViewModelProvider.Factory {
            @Suppress("UNCHECKED_CAST")
            override fun <T : ViewModel> create(modelClass: Class<T>): T =
                LearningViewModel(repository, preferences) as T
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { val dark by viewModel.darkMode.collectAsState(); MaterialTheme(colorScheme = if (dark) darkColorScheme() else lightColorScheme()) { DigitalApp(viewModel, dark) } }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun DigitalApp(viewModel: LearningViewModel, darkMode: Boolean) {
    val nav = rememberNavController()
    val backStack by nav.currentBackStackEntryAsState()
    val currentRoute = backStack?.destination?.route
    val completed by viewModel.completedLessons.collectAsState()
    Scaffold(
        topBar = { TopAppBar(title = { Text("Central de Letramento Digital", fontWeight = FontWeight.Bold) }) },
        bottomBar = {
            NavigationBar {
                NavigationBarItem(currentRoute == "home", { nav.navigate("home") { popUpTo(nav.graph.findStartDestination().id) { saveState = true }; launchSingleTop = true; restoreState = true } }, { androidx.compose.material3.Icon(Icons.Default.Home, null) }, label = { Text("Início") })
                NavigationBarItem(currentRoute == "lessons", { nav.navigate("lessons") { launchSingleTop = true } }, { androidx.compose.material3.Icon(Icons.Default.Book, null) }, label = { Text("Aprender") })
                NavigationBarItem(currentRoute == "history", { nav.navigate("history") { launchSingleTop = true } }, { androidx.compose.material3.Icon(Icons.Default.CheckCircle, null) }, label = { Text("Histórico") })
                NavigationBarItem(currentRoute == "settings", { nav.navigate("settings") { launchSingleTop = true } }, { androidx.compose.material3.Icon(Icons.Default.Settings, null) }, label = { Text("Ajustes") })
            }
        }
    ) { padding ->
        NavHost(navController = nav, startDestination = "home", modifier = Modifier.padding(padding)) {
            composable("home") { HomeScreen(onLearn = { nav.navigate("lessons") }, viewModel = viewModel) }
            composable("lessons") { LessonsScreen(onOpen = { nav.navigate("lesson/$it") }) }
            composable("lesson/{id}", arguments = listOf(navArgument("id") { type = NavType.IntType })) { entry ->
                val id = entry.arguments?.getInt("id") ?: 0
                val lesson = lessons.firstOrNull { it.id == id }
                if (lesson != null) LessonScreen(lesson, onComplete = { viewModel.completeLesson(lesson.id, lesson.title); nav.navigate("history") })
            }
            composable("history") { HistoryScreen(completed.map { it.lessonId to it.title }, onDelete = viewModel::deleteRecord, onClear = viewModel::clearHistory) }
            composable("settings") { SettingsScreen(darkMode, viewModel::setDarkMode) }
        }
    }
}

@Composable
private fun HomeScreen(onLearn: () -> Unit, viewModel: LearningViewModel) {
    val remote by viewModel.remoteState.collectAsState()
    LazyColumn(Modifier.fillMaxSize(), contentPadding = PaddingValues(20.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
        item { Text("Olá! Vamos navegar com segurança?", fontSize = 27.sp, fontWeight = FontWeight.Bold) }
        item { Text("Aprenda a reconhecer golpes digitais com orientações simples e práticas.", fontSize = 19.sp) }
        item { Button(onClick = onLearn, modifier = Modifier.fillMaxWidth()) { Text("VER TUTORIAIS", fontSize = 18.sp) } }
        item { Text("Dica importante", fontSize = 21.sp, fontWeight = FontWeight.Bold) }
        item { Card(Modifier.fillMaxWidth()) { Text("Nunca compartilhe senhas ou códigos recebidos por mensagem. Na dúvida, pare e confirme por um canal oficial.", Modifier.padding(18.dp), fontSize = 18.sp) } }
        item { Text("Conteúdo externo de demonstração (API)", fontSize = 20.sp, fontWeight = FontWeight.Bold) }
        when (val state = remote) {
            RemoteUiState.Loading -> item { Row(verticalAlignment = Alignment.CenterVertically) { CircularProgressIndicator(); Text("  Carregando conteúdo...", fontSize = 17.sp) } }
            is RemoteUiState.Success -> items(state.items) { post -> Card(Modifier.fillMaxWidth()) { Column(Modifier.padding(14.dp)) { Text(post.title.replaceFirstChar { it.uppercase() }, fontWeight = FontWeight.Bold); Spacer(Modifier.height(6.dp)); Text(post.body) } } }
            is RemoteUiState.Error -> item { Column { Text("Não foi possível carregar: ${state.message}"); Button(onClick = viewModel::refreshCommunityContent) { Text("Tentar novamente") } } }
        }
    }
}

@Composable
private fun LessonsScreen(onOpen: (Int) -> Unit) {
    LazyColumn(Modifier.fillMaxSize(), contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        item { Text("Tutoriais de segurança", fontSize = 25.sp, fontWeight = FontWeight.Bold) }
        items(lessons) { lesson -> Card(Modifier.fillMaxWidth(), onClick = { onOpen(lesson.id) }) { Column(Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) { Text(lesson.title, fontSize = 21.sp, fontWeight = FontWeight.Bold); Text(lesson.description, fontSize = 17.sp); Text("TOQUE PARA ABRIR", color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold) } } }
    }
}

@Composable
private fun LessonScreen(lesson: Lesson, onComplete: () -> Unit) {
    var showDialog by rememberSaveable { mutableStateOf(false) }
    Column(Modifier.fillMaxSize().padding(20.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
        Text(lesson.title, fontSize = 27.sp, fontWeight = FontWeight.Bold)
        Text(lesson.description, fontSize = 19.sp)
        lesson.steps.forEachIndexed { index, step -> Text("${index + 1}. $step", fontSize = 18.sp) }
        Button(onClick = { showDialog = true }, modifier = Modifier.fillMaxWidth()) { Text("Concluir tutorial", fontSize = 18.sp) }
    }
    if (showDialog) AlertDialog(
        onDismissRequest = { showDialog = false },
        title = { Text("Confirmar conclusão") },
        text = { Text("Deseja registrar este tutorial como concluído no histórico?") },
        confirmButton = { TextButton(onClick = { showDialog = false; onComplete() }) { Text("Confirmar") } },
        dismissButton = { TextButton(onClick = { showDialog = false }) { Text("Cancelar") } }
    )
}

@Composable
private fun HistoryScreen(records: List<Pair<Int, String>>, onDelete: (Int) -> Unit, onClear: () -> Unit) {
    var pendingDelete by remember { mutableStateOf<Int?>(null) }
    var confirmClear by remember { mutableStateOf(false) }
    Column(Modifier.fillMaxSize().padding(16.dp)) {
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
            Text("Tutoriais concluídos", fontSize = 23.sp, fontWeight = FontWeight.Bold)
            TextButton(onClick = { confirmClear = true }, enabled = records.isNotEmpty()) { Text("Limpar tudo") }
        }
        if (records.isEmpty()) Text("Nenhum tutorial concluído ainda. Acesse Aprender para começar.", fontSize = 18.sp)
        else LazyColumn(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            items(records, key = { it.first }) { record -> Card(Modifier.fillMaxWidth()) { Row(Modifier.padding(14.dp), verticalAlignment = Alignment.CenterVertically) { Column(Modifier.weight(1f)) { Text(record.second, fontWeight = FontWeight.Bold, fontSize = 18.sp); Text("Concluído e salvo neste aparelho") }; TextButton(onClick = { pendingDelete = record.first }) { Text("Excluir") } } } }
        }
    }
    pendingDelete?.let { id -> AlertDialog(onDismissRequest = { pendingDelete = null }, title = { Text("Excluir registro?") }, text = { Text("Este item será removido do histórico salvo.") }, confirmButton = { TextButton(onClick = { onDelete(id); pendingDelete = null }) { Text("Excluir") } }, dismissButton = { TextButton(onClick = { pendingDelete = null }) { Text("Cancelar") } }) }
    if (confirmClear) AlertDialog(onDismissRequest = { confirmClear = false }, title = { Text("Limpar histórico?") }, text = { Text("Todos os registros de conclusão serão apagados.") }, confirmButton = { TextButton(onClick = { onClear(); confirmClear = false }) { Text("Limpar") } }, dismissButton = { TextButton(onClick = { confirmClear = false }) { Text("Cancelar") } })
}

@Composable
private fun SettingsScreen(darkMode: Boolean, onDarkModeChange: (Boolean) -> Unit) {
    Column(Modifier.fillMaxSize().padding(20.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
        Text("Preferências", fontSize = 26.sp, fontWeight = FontWeight.Bold)
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
            Column(Modifier.weight(1f)) { Text("Modo escuro", fontSize = 19.sp, fontWeight = FontWeight.SemiBold); Text("Sua preferência fica salva no aparelho.") }
            Switch(checked = darkMode, onCheckedChange = onDarkModeChange)
        }
        Text("Central de Letramento Digital — projeto acadêmico de prevenção de golpes e inclusão digital.")
    }
}
