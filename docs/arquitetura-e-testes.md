# Arquitetura, requisitos e roteiro de validação

## Mapeamento dos requisitos

| Requisito do enunciado | Implementação no projeto |
|---|---|
| Kotlin idiomático e estados | Data classes para dados; `RemoteUiState` como sealed interface; null safety e lambdas. |
| Jetpack Compose / Material 3 | Telas declarativas com Scaffold, TopAppBar, NavigationBar, Cards, Buttons, Switch e LazyColumn. |
| MVVM + StateFlow | `LearningViewModel` expõe `StateFlow` e não recebe Context. |
| Repository + Data Sources | `LearningRepository` coordena DAO Room e serviço Retrofit. |
| Navigation Compose | NavHost com Início, Aprender, detalhe do tutorial, Histórico e Ajustes. |
| AlertDialog | Confirma conclusão, exclusão de registro e limpeza do histórico. |
| Coroutines + Retrofit | Requisição suspend executada no `viewModelScope`; estados Loading, Success e Error. |
| Room CRUD + Flow | Entity, DAO com Create/Read/Update/Delete e Database. Leitura é `Flow<List<LessonRecord>>`. |
| Preferências | Modo escuro armazenado no Preferences DataStore. |

## Roteiro de teste manual

1. Abrir a tela Início e verificar o carregamento do conteúdo remoto.
2. Desligar a internet e atualizar/reabrir para verificar a mensagem de erro e o botão de nova tentativa; depois religar a internet.
3. Abrir Aprender, entrar em um tutorial e selecionar Concluir tutorial.
4. Confirmar no AlertDialog e verificar se o item aparece em Histórico.
5. Excluir um item e cancelar; verificar que continua no histórico.
6. Excluir novamente e confirmar; verificar que desaparece.
7. Concluir mais de um tutorial e testar Limpar tudo com cancelamento e confirmação.
8. Em Ajustes, alternar Modo escuro, fechar e reabrir o app para verificar persistência da preferência.

## Limites conhecidos / melhorias futuras

- O endpoint JSONPlaceholder é um mock de API e retorna textos genéricos; não deve ser apresentado como fonte oficial de prevenção a fraudes.
- A tela de ajustes persiste a preferência e aplica o esquema de cores na interface.
- Antes da avaliação, executar o roteiro acima em emulador/aparelho e corrigir qualquer incompatibilidade do ambiente local.
