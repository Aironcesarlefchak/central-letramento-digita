# Central de Letramento Digital e Prevenção de Golpes

**Projeto Integrador — Afya | Análise e Desenvolvimento de Sistemas**  
**Tema 18:** Central de Letramento Digital e Prevenção de Golpes  
**Modalidade:** desenvolvimento individual

## 1. Apresentação

Aplicativo Android educativo destinado a pessoas idosas e pessoas em processo de inclusão digital. O objetivo é apresentar orientações simples para reconhecer golpes virtuais e adotar práticas básicas de segurança no uso do celular e de serviços digitais.

## 2. Funcionalidades demonstrativas

- Tela inicial com orientações preventivas.
- Catálogo de tutoriais.
- Conteúdos sobre Pix falso, boleto adulterado, WhatsApp clonado e links suspeitos.
- Instruções organizadas em passos curtos.
- Navegação entre início, lista e detalhes.
- Diálogo de confirmação ao concluir a leitura de um tutorial.

## 3. Tecnologias

- Kotlin
- Android
- Jetpack Compose
- Material 3
- Navigation Compose
- Gradle Kotlin DSL

As dependências de Room, DataStore e Retrofit estão declaradas no projeto como preparação para as próximas etapas. **A implementação completa dessas integrações ainda está pendente**; não afirmar que persistência local ou consumo de API estão concluídos até implementar e testar esses recursos.

## 4. Arquitetura e evolução

A arquitetura-alvo definida para o projeto é:

`UI (Compose) → ViewModel → Repository → Data Source`

Próximas etapas técnicas:
1. Criar entidades, DAO e banco Room.
2. Implementar Repository e ViewModel com `StateFlow`.
3. Salvar preferências com DataStore.
4. Implementar Retrofit, Coroutines e estados Loading/Success/Error.
5. Criar testes e validar a experiência com usuários voluntários.

## 5. Como executar

1. Instale o Android Studio.
2. Abra esta pasta no Android Studio.
3. Aguarde a sincronização do Gradle.
4. Inicie um emulador Android ou conecte um aparelho com depuração USB.
5. Execute a configuração `app`.

Requisitos de build definidos no projeto: Android Gradle Plugin 8.7.3, Kotlin 2.0.21 e SDK de compilação 35. A primeira sincronização exige internet para baixar dependências.

## 6. Estrutura do repositório

```text
CentralLetramentoDigital/
├── app/
│   ├── build.gradle.kts
│   └── src/main/
│       ├── AndroidManifest.xml
│       └── java/br/com/afya/letramentodigital/
│           └── MainActivity.kt
├── docs/
│   ├── escopo-e-requisitos.md
│   └── planejamento-git.md
├── .gitignore
├── build.gradle.kts
├── gradle.properties
├── settings.gradle.kts
└── README.md
```

## 7. Responsável

Projeto desenvolvido individualmente. Não há integrantes adicionais ou docente informado para preencher nesta versão.

## 8. Cuidados e limitações

O aplicativo é educativo e não substitui orientação bancária, jurídica ou técnica. Não solicite nem armazene senhas, códigos de autenticação, dados bancários ou documentos pessoais. Os exemplos educativos devem ser revisados antes de uma publicação para o público.

## 9. Licença

Projeto acadêmico. Uso e distribuição sujeitos às orientações da instituição.
