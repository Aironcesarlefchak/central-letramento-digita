# Planejamento de versionamento Git

## Fluxo recomendado
- `main`: versão estável do projeto.
- `feature/tela-inicial`: implementação da tela inicial.
- `feature/catalogo-tutoriais`: lista de tutoriais.
- `feature/detalhes-tutorial`: conteúdo detalhado e diálogo.
- `docs/readme`: documentação.

## Convenção de commits
Utilizar mensagens curtas no padrão Conventional Commits:
- `docs: adiciona README do projeto`
- `feat: cria tela inicial`
- `feat: adiciona catálogo de tutoriais`
- `feat: implementa detalhes dos golpes`
- `fix: corrige navegação entre telas`
- `chore: configura arquivos do projeto`

## Transparência acadêmica
Registrar apenas alterações realmente realizadas. Não criar commits retroativos fictícios nem simular participação de outras pessoas. Como o projeto está sendo tratado como individual, manter o histórico correspondente ao trabalho efetivo.

## Pull Requests
Mesmo em projeto individual, pode-se abrir Pull Requests para revisar uma feature antes de integrá-la à `main`. Isso é opcional e não substitui commits reais.
