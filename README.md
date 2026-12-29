# MyContacts

![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![JavaFX](https://img.shields.io/badge/JavaFX-007396?style=for-the-badge&logo=java&logoColor=white)
![SQLite](https://img.shields.io/badge/SQLite-003B57?style=for-the-badge&logo=sqlite&logoColor=white)
![JUnit](https://img.shields.io/badge/JUnit_4-25A162?style=for-the-badge&logo=junit5&logoColor=white)

## 📌 Contexto Institucional e Acadêmico
Este projeto foi desenvolvido como parte das atividades práticas de consolidação técnica da **Trilha de Desenvolvimento Java** dentro do programa **Capacita IREDE**.

O **Capacita IREDE** é um programa de Capacitação e Residência Tecnológica financiado e promovido pelo **Ministério da Ciência, Tecnologia e Inovação (MCTI)** do Governo Federal, executado e coordenado pelo **IREDE** — instituição de referência em transformação digital e pesquisa no Nordeste. O programa visa impulsionar a carreira de jovens talentos no estado do Ceará, alinhando fundamentos teóricos sólidos com as exigências mais modernas do mercado digital.

---

## 💻 Sobre o Projeto: MyContacts
O **MyContacts** é uma aplicação desktop com interface gráfica (**JavaFX**) e persistência de dados em banco relacional (**SQLite**), projetada para o gerenciamento dinâmico de uma agenda de contatos. O objetivo do sistema é aplicar de forma rigorosa os pilares da **Programação Orientada a Objetos (POO)**, padrões de arquitetura **MVC/DAO**, validação de dados e **testes automatizados**.

### 🚀 Funcionalidades Principais
- **Interface Gráfica (JavaFX + FXML):** Tela principal com listagem e gerenciamento de contatos, além de formulário dedicado para criação e edição.
- **CRUD Completo com SQLite:** Inserção, listagem, atualização e remoção de contatos persistidos em banco de dados local (`agenda.db`) utilizando `PreparedStatement` para maior segurança contra *SQL Injection*.
- **Polimorfismo e Herança:** Suporte a contatos convencionais e contatos comerciais (incluindo o atributo corporativo `empresa`).
- **Validação de Dados e E-mail (Regex):** Checagem de campos obrigatórios no próprio modelo (`validar()`) e validação semântica de e-mails com expressões regulares.
- **Tratamento de Exceções Customizado:** Exceções específicas de domínio (`ContatoException` e `ContatoNaoEncontradoException`) para regras de negócio e buscas.
- **Testes Automatizados (JUnit 4):** Suíte de testes unitários e de repositório utilizando banco SQLite em memória (`jdbc:sqlite::memory:`).

---

## 🗂️ Arquitetura do Sistema e Organização de Pacotes

A aplicação segue a separação de responsabilidades nos padrões **MVC** e **DAO**:

```text
MyContacts/
├── src/
│   ├── app/
│   │   ├── Launcher.java          # Ponto de entrada alternativo para execução JavaFX.
│   │   ├── MainApplication.java   # Inicialização da aplicação JavaFX e banco de dados.
│   │   └── Main.java              # Versão de execução via console.
│   ├── controller/
│   │   ├── Agenda.java            # Regras de negócio e manipulação em memória (genérica).
│   │   ├── ContatoController.java # Controlador da tela principal.
│   │   └── ContatoFormController.java # Controlador do formulário de contato.
│   ├── database/
│   │   ├── DatabaseInitializer.java # Criação/inicialização das tabelas SQLite.
│   │   └── Conexao.java           # Gerenciamento de conexão JDBC com SQLite.
│   ├── exceptions/
│   │   ├── ContatoException.java  # Exceção customizada para validações e regras de negócio.
│   │   └── ContatoNaoEncontradoException.java # Exceção para erros de busca.
│   ├── model/
│   │   ├── Contato.java           # Classe base com id, nome, telefone, email e validar().
│   │   └── ContatoComercial.java  # Subclasse com o atributo empresa e validação sobrescrita.
│   ├── repository/
│   │   └── ContatoRepository.java # Camada DAO com operações CRUD via PreparedStatement.
│   ├── utils/
│   │   └── ValidadorEmail.java    # Utilitário estático com Regex para validação de e-mails.
│   └── view/
│       ├── Principal.fxml         # Layout da tela principal.
│       └── ContatoForm.fxml       # Layout do formulário de cadastro/edição.
└── test/
    ├── model/
    │   └── ContatoTest.java       # Testes unitários dos modelos e validações.
    └── repository/
        └── ContatoRepositoryTest.java # Testes de integração com SQLite em memória.

```

---

## 🛠️ Conceitos de Programação Aplicados

* **Encapsulamento:** Atributos privados (`private`) expostos apenas via `getters` e `setters`.
* **Herança e Polimorfismo:** `ContatoComercial extends Contato`, com sobrescrita de métodos (`@Override`) em `validar()` e `toString()`.
* **Generics:** Uso de estrutura genérica `Agenda<T extends Contato>` para manipulação tipada de contatos.
* **Persistência com JDBC/SQLite:** Mapeamento entre objetos Java e registros relacionais com `PreparedStatement`.
* **Qualidade de Software:** Testes automatizados com **JUnit 4** e isolamento de dados usando banco em memória.

---

## 📦 Como Executar a Aplicação

### Pré-requisitos

* **JDK** compatível (ex.: Java 21 / 25).
* **JavaFX SDK** correspondente ao seu sistema operacional (Windows/Linux/macOS).
* Bibliotecas no *Build Path* / *Classpath*:
* `sqlite-jdbc`
* `junit-4.13.2` e `hamcrest-core-1.3` (para os testes)



### Execução no Eclipse

1. Importe o projeto **MyContacts** no Eclipse.
2. Em **Properties > Java Build Path > Libraries**, configure os JARs do **JavaFX SDK** (`lib/`), do **SQLite JDBC** e do **JUnit 4**.
3. Em **Run > Run Configurations...**, selecione `app.Launcher` e adicione nos **VM arguments** (ajustando o caminho para a sua pasta do JavaFX SDK):
```text
--module-path "CAMINHO_PARA/javafx-sdk/lib" --add-modules javafx.controls,javafx.fxml -Dprism.order=sw --enable-native-access=ALL-UNNAMED




4. Execute `app.Launcher` como **Java Application**.

### Execução dos Testes (JUnit 4)

1. No **Package Explorer**, clique com o botão direito na pasta `test/`.
2. Selecione **Run As > JUnit Test**.
