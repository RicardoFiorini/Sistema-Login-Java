// src/App.java

import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        AuthService authService = new AuthService();
        Scanner scanner = new Scanner(System.in);
        int opcao = -1;

        while (opcao != 0) {
            System.out.println("\n--- SISTEMA DE LOGIN SEGURO ---");
            System.out.println("1. Registrar novo usuário");
            System.out.println("2. Fazer Login");
            System.out.println("0. Sair");
            System.out.print("Escolha uma opção: ");

            try {
                opcao = Integer.parseInt(scanner.nextLine());

                switch (opcao) {
                    case 1:
                        registrarUsuario(scanner, authService);
                        break;
                    case 2:
                        fazerLogin(scanner, authService);
                        break;
                    case 0:
                        System.out.println("Encerrando o sistema...");
                        break;
                    default:
                        System.out.println("Opção inválida.");
                        break;
                }
            } catch (NumberFormatException e) {
                System.out.println("Erro: Entrada inválida. Por favor, digite um número.");
            }
        }
        scanner.close();
    }

    private static void registrarUsuario(Scanner scanner, AuthService authService) {
        System.out.print("Digite o nome de usuário desejado: ");
        String username = scanner.nextLine();
        System.out.print("Digite a senha: ");
        String senha = scanner.nextLine();

        authService.registrar(username, senha);
    }

    private static void fazerLogin(Scanner scanner, AuthService authService) {
        System.out.print("Digite seu nome de usuário: ");
        String username = scanner.nextLine();
        System.out.print("Digite sua senha: ");
        String senha = scanner.nextLine();

        if (authService.login(username, senha)) {
            System.out.println("\n=================================");
            System.out.println("Login bem-sucedido! Bem-vindo, " + username + "!");
            System.out.println("=================================");
        } else {
            System.out.println("\n***********************************");
            System.out.println("Falha no login. Usuário ou senha incorretos.");
            System.out.println("***********************************");
        }
    }
}