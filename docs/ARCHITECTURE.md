# Arquitetura do Projeto Atrium (DDD)

Este documento descreve a arquitetura baseada em **Domain-Driven Design (DDD)** adaptada para o desenvolvimento Android no projeto Atrium.

## Princípios Gerais

1.  **Separação de Preocupações (SoC):** Cada camada tem uma responsabilidade única e bem definida.
2.  **Independência de Framework:** A lógica de negócio (Domínio) não deve depender de detalhes da UI ou de bibliotecas externas (como Retrofit ou Room).
3.  **Testabilidade:** A separação permite testar a lógica de negócio isoladamente através de testes unitários.

---

## Camadas da Arquitetura

### 1. Camada de Domínio (`com.atrium.domain`)
É a camada central e mais importante. Contém as regras de negócio puras.
- **Model:** Entidades de negócio (ex: `User`).
- **Repository (Interfaces):** Define o contrato de como os dados devem ser acessados, sem se preocupar de onde eles vêm.
- **UseCase:** Representa uma ação específica que o usuário pode realizar (ex: `LoginUseCase`). Orquestra a lógica de negócio e os repositórios.

*Dependências:* Nenhuma.

### 2. Camada de Dados (`com.atrium.data`)
Responsável por gerenciar o acesso aos dados (Rede, Banco de Dados Local, Cache).
- **Repository (Implementações):** Implementa as interfaces definidas no domínio.
- **DataSource (Opcional):** Interfaces para chamadas de API (Retrofit) ou DAOs (Room).
- **Mappers:** Converte modelos de dados (DTOs) em modelos de domínio.

*Dependências:* Depende da camada de **Domínio**.

### 3. Camada de UI / Apresentação (`com.atrium.ui`)
Responsável por exibir dados na tela e capturar interações do usuário.
- **Screen (Compose):** Define a interface visual.
- **ViewModel:** Mantém o estado da UI e se comunica com os **UseCases**. Utiliza `State` do Compose ou `Flow` para notificar a UI.
- **Theme:** Definições de cores, tipografia e formas.

*Dependências:* Depende da camada de **Domínio**.

---

## Fluxo de Dados (Unidirecional)

1.  A **UI** captura um evento (ex: clique no botão de login).
2.  O **ViewModel** recebe o evento e chama o **UseCase** correspondente.
3.  O **UseCase** executa a lógica de negócio e solicita dados ao **Repository** (interface).
4.  O **Repository (Impl)** busca os dados (da rede ou banco) e os retorna para o UseCase.
5.  O **UseCase** retorna o resultado para o **ViewModel**.
6.  O **ViewModel** atualiza o estado da **UI**, que reage e se redesenha.

---

## Guia de Pastas

```text
app/src/main/java/com/atrium/
├── domain/
│   ├── model/         # Entidades puras
│   ├── repository/    # Interfaces de repositório
│   └── usecase/       # Regras de negócio/Ações
├── data/
│   ├── repository/    # Implementação dos repositórios
│   └── remote/        # APIs e DataSources
└── ui/
    ├── component/     # Componentes reutilizáveis
    ├── feature/       # Telas organizadas por funcionalidade (ex: login, home)
    └── theme/         # Design System do app
```
