# Central de Letramento Digital e Prevenção de Golpes

Aplicativo Android acadêmico desenvolvido em Kotlin e Jetpack Compose, inspirado no tema 18 do Catálogo de Projetos Integradores da Afya. O objetivo é apoiar a autonomia digital, especialmente de pessoas idosas, por meio de orientações simples para reconhecer golpes comuns.

## Funcionalidades implementadas

- Tela inicial com orientação de segurança e conteúdo remoto de demonstração.
- Tutoriais sobre Pix falso, boleto adulterado, WhatsApp clonado, links suspeitos e falso suporte bancário.
- Registro de tutoriais concluídos em banco local Room.
- Histórico reativo com Flow e opção de excluir um registro ou limpar o histórico, sempre com confirmação em AlertDialog.
- Preferência de modo escuro persistida com Preferences DataStore.
- Consumo assíncrono de API REST via Retrofit, Coroutines e estados Loading, Success e Error, com ação para tentar novamente.
- Navegação Compose com quatro destinos principais: Início, Aprender, Histórico e Ajustes.

## Arquitetura

A aplicação utiliza separação em camadas:

- **UI:** `MainActivity.kt` e funções Composable; apresenta telas e encaminha eventos.
- **ViewModel:** `LearningViewModel`; mantém estado observável com StateFlow e executa operações em `viewModelScope`.
- **Repository:** `LearningRepository`; centraliza acesso aos dados locais e remotos.
- **Data Source local:** Room (`LessonRecord`, `LessonRecordDao`, `AppDatabase`).
- **Data Source remoto:** Retrofit (`TipApi`, `RemotePost`).
- **Preferências:** `UserPreferences`, baseado em Preferences DataStore.

Fluxo principal: UI → ViewModel → Repository → Room/Retrofit/DataStore.

## API de demonstração

O projeto usa `https://jsonplaceholder.typicode.com/posts?_limit=5` como API REST mockada de demonstração para exercitar Retrofit, serialização JSON, coroutines e estados de carregamento/erro. Os textos retornados são conteúdo genérico de demonstração, não aconselhamento oficial de segurança. Para uma entrega institucional final, a equipe pode substituir o endpoint por uma API própria ou por conteúdo validado relacionado à prevenção de golpes.

## Requisitos

- Android Studio recente com suporte a Kotlin 2.0.21.
- Android SDK 35 instalado.
- JDK 17 (recomendado pelo Android Gradle Plugin 8.7.3).
- Conexão com a internet para sincronizar dependências e testar a API.

## Como abrir e executar

1. Baixe/clique em **Code → Download ZIP** no GitHub ou clone o repositório.
2. No Android Studio, escolha **Open** e selecione a pasta raiz que contém `settings.gradle.kts`.
3. Aguarde a sincronização do Gradle.
4. Execute em emulador ou aparelho Android (Android 8.0/API 26 ou superior).

## Banco de dados

A tabela `lesson_records` armazena o identificador e o título do tutorial concluído, além do instante de conclusão. O DAO disponibiliza consulta via `Flow<List<LessonRecord>>` e operações de inserir, atualizar, excluir e limpar.

## Observações acadêmicas

- O repositório deve refletir contribuições reais dos integrantes. Não foram criados nomes, commits ou participações fictícias.
- O enunciado fornecido prevê equipes de três integrantes. Caso a atividade seja individual, confirme com o professor a autorização para entrega individual.
- O código foi preparado para abrir no Android Studio, mas precisa ser sincronizado e executado no ambiente Android antes da entrega para validar SDK, dependências e funcionamento no dispositivo.
