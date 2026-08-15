package com.seuprojeto;

import java.util.Scanner;

public class App {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        UsuarioService service = new UsuarioService();

        int opcao;

        do {

            System.out.println("\n================================");
            System.out.println("       SISTEMA DE USUÁRIOS");
            System.out.println("================================");
            System.out.println("1 - Cadastrar usuário");
            System.out.println("2 - Listar usuários");
            System.out.println("3 - Buscar usuário");
            System.out.println("4 - Editar usuário");
            System.out.println("5 - Remover usuário");
            System.out.println("0 - Sair");
            System.out.println("================================");

            System.out.print("Escolha uma opção: ");

            try {

                opcao = Integer.parseInt(scanner.nextLine());

            } catch (NumberFormatException e) {

                System.out.println("\n❌ Digite apenas números.");
                opcao = -1;
            }


            switch (opcao) {

                // =========================
                // CADASTRAR
                // =========================

                case 1:

                    System.out.println("\n===== CADASTRAR USUÁRIO =====");

                    System.out.print("Digite o nome: ");
                    String nome = scanner.nextLine();

                    if (nome.trim().isEmpty()) {
                        System.out.println("❌ O nome não pode ficar vazio.");
                        break;
                    }

                    System.out.print("Digite o email: ");
                    String email = scanner.nextLine();

                    if (email.trim().isEmpty()) {
                        System.out.println("❌ O email não pode ficar vazio.");
                        break;
                    }

                    if (!email.contains("@")) {
                        System.out.println("❌ Digite um email válido.");
                        break;
                    }

                    service.cadastrar(nome, email);

                // =========================
                // LISTAR
                // =========================

                case 2:

                    service.listar();

                    break;


                // =========================
                // BUSCAR
                // =========================

                case 3:

                    System.out.print(
                            "\nDigite o ID do usuário: "
                    );

                    try {

                        int idBusca =
                                Integer.parseInt(scanner.nextLine());

                        service.buscarPorId(idBusca);

                    } catch (NumberFormatException e) {

                        System.out.println(
                                "❌ ID inválido."
                        );
                    }

                    break;


                // =========================
                // EDITAR
                // =========================

                case 4:

                    System.out.println("\n===== EDITAR USUÁRIO =====");

                    try {

                        System.out.print("Digite o ID: ");

                        int idEditar =
                                Integer.parseInt(scanner.nextLine());

                        System.out.print("Novo nome: ");
                        String novoNome =
                                scanner.nextLine();

                        System.out.print("Novo email: ");
                        String novoEmail =
                                scanner.nextLine();

                        service.editar(
                                idEditar,
                                novoNome,
                                novoEmail
                        );

                    } catch (NumberFormatException e) {

                        System.out.println(
                                "❌ ID inválido."
                        );
                    }

                    break;


                // =========================
                // REMOVER
                // =========================

                case 5:

                    System.out.println("\n===== REMOVER USUÁRIO =====");

                    try {

                        System.out.print("Digite o ID: ");

                        int idRemover =
                                Integer.parseInt(scanner.nextLine());

                        System.out.print(
                                "Tem certeza que deseja remover? (s/n): "
                        );

                        String confirmacao =
                                scanner.nextLine();

                        if (confirmacao.equalsIgnoreCase("s")) {

                            service.remover(idRemover);

                        } else {

                            System.out.println(
                                    "Operação cancelada."
                            );
                        }

                    } catch (NumberFormatException e) {

                        System.out.println(
                                "❌ ID inválido."
                        );
                    }

                    break;


                // =========================
                // SAIR
                // =========================

                case 0:

                    System.out.println(
                            "\n👋 Programa encerrado!"
                    );

                    break;


                default:

                    System.out.println(
                            "\n❌ Opção inválida!"
                    );
            }

        } while (opcao != 0);


        scanner.close();
    }
}