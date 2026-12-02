# ToDoList

Aplicativo Android desenvolvido em **Kotlin** para gerenciamento de tarefas (lista de afazeres), 
criado no contexto da disciplina de **Sistemas para Dispositivos Móveis (SDM)** — IFSP Câmpus São Carlos.

## Funcionalidades

- Listagem de tarefas com `RecyclerView`
- Criação de novas tarefas
- Visualização e edição de tarefas existentes
- Persistência local de dados com **Room** (`SQLite`)
- Navegação entre telas com **Jetpack Navigation** e passagem tipada de argumentos via **Safe Args**

## Tecnologias e Recursos Utilizados

- **Linguagem:** Kotlin
- **Interface:** Android Views (XML), `Fragment`, `RecyclerView` e **ViewBinding**
- **Navegação:** Jetpack Navigation Component + Safe Args
- **Persistência:** Room (`TaskDao`, `ToDoListDatabase`, `entity`)
- **Arquitetura:** Organização em camadas (`model`, `view`, `controller`/`presenter`/`viewmodel` — `MainController`, `TaskPresenter`, `TaskViewModel`)
- **IDE:** Android Studio

## Demonstração do aplicativo

<img src="imagens/telaInicial.jpeg" width="250" alt="Tela inicial">

<img src="imagens/telaAdd.jpeg" width="250" alt="Tela 2">


Desenvolvido por **Vania** — IFSP Câmpus São Carlos.
