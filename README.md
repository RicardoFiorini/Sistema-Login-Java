# 🔒 Sistema de Login com Criptografia (SHA-256)

![Status](https://img.shields.io/badge/status-conclu%C3%ADdo-green)

Uma aplicação de console em **Java puro** que implementa um sistema de autenticação seguro. O principal objetivo deste projeto é demonstrar a prática fundamental de segurança de **nunca armazenar senhas em texto puro**, utilizando um algoritmo de hash criptográfico (SHA-256) para proteger as credenciais dos usuários.

## ✨ Funcionalidades

-   **Registro de Usuário:** Permite que novos usuários criem uma conta.
-   **Login Seguro:** Autentica usuários comparando o hash da senha fornecida com o hash armazenado.
-   **Armazenamento com Hash:** As senhas são processadas pelo algoritmo SHA-256 e apenas o hash resultante é salvo.
-   **Persistência de Dados:** As credenciais (usuário e hash da senha) são salvas em um arquivo `usuarios.txt`.

## 🔑 O Conceito: Hashing de Senhas

A segurança deste sistema reside no hashing. Um hash é uma "impressão digital" de um dado.

1.  Quando um usuário se registra, nós geramos o hash da senha dele: `senha123` -> `ef92b778bafe771e89245b89ec9...`
2.  Nós salvamos o **hash**, e não a senha original.
3.  Quando ele tenta logar, geramos o hash da senha que ele digitou e comparamos com o hash que temos guardado.
4.  Se os hashes forem idênticos, o login é bem-sucedido.

Isso significa que, mesmo que um invasor tenha acesso ao nosso banco de dados (`usuarios.txt`), ele não terá acesso às senhas originais dos usuários.

## 🛠️ Tecnologias e Conceitos

-   **Linguagem:** Java 21
-   **Segurança:** `MessageDigest` para hashing com **SHA-256**.
-   **Estrutura de Dados:** `HashMap` para acesso rápido aos dados do usuário em memória.
-   **Persistência:** `FileWriter` e `FileReader` para I/O.

## 🚀 Como Executar o Projeto

1.  **Clone o repositório:**
    ```bash
    git clone [https://github.com/RicardoFiorini/SistemaLogin.git](https://github.com/RicardoFiorini/SistemaLogin.git)
    ```

2.  **Navegue até o diretório do projeto:**
    ```bash
    cd SistemaLogin
    ```

3.  **Compile os arquivos Java:**
    ```bash
    javac src/*.java
    ```

4.  **Execute a aplicação:**
    ```bash
    java -cp src App
    ```

## 📂 Estrutura do Projeto

```
SistemaLogin/
└── src/
    ├── App.java          # (View) Interface de linha de comando para o usuário.
    └── AuthService.java  # (Service) Lógica de negócio, incluindo registro, login e hashing.
```

## ✒️ Autor

Projeto desenvolvido por **Ricardo Fiorini Cuato**.

[<img src="https://img.shields.io/badge/linkedin-%230077B5.svg?&style=for-the-badge&logo=linkedin&logoColor=white" />](https://www.linkedin.com/in/ricardofiorini/)
[<img src="https://img.shields.io/badge/GitHub-100000?style=for-the-badge&logo=github&logoColor=white" />](https://github.com/RicardoFiorini)

---