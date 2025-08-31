package com.ti2cc;

import java.util.Scanner;

public class Principal {

    public static void main(String[] args) {

        DAO dao = new DAO();
        dao.conectar();

        Scanner sc = new Scanner(System.in);
        int opcao = 0;

        do {
            System.out.println("\n==== MENU ====");
            System.out.println("1 - Listar filmes");
            System.out.println("2 - Inserir filme");
            System.out.println("3 - Atualizar filme");
            System.out.println("4 - Excluir filme");
            System.out.println("5 - Sair");
            System.out.print("Escolha uma opção: ");

            opcao = sc.nextInt();
            sc.nextLine();

            switch (opcao) {
                case 1: // Listar
                    Filme[] filmes = dao.getFilmes();
                    if (filmes != null && filmes.length > 0) {
                        System.out.println("==== Filmes cadastrados ====");
                        for (Filme f : filmes) {
                            System.out.println(f.toString());
                        }
                    } else {
                        System.out.println("Nenhum filme encontrado.");
                    }
                    break;

                case 2: // Inserir
                    System.out.print("Número: ");
                    int numero = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Titulo: ");
                    String titulo = sc.nextLine();
                    System.out.print("Genero: ");
                    String genero = sc.nextLine();
                    System.out.print("Ano: ");
                    int ano = sc.nextInt();
                    sc.nextLine();

                    Filme novoFilme = new Filme(numero, titulo, genero, ano);
                    if (dao.inserirFilme(novoFilme)) {
                        System.out.println("Filme inserido com sucesso!");
                    } else {
                        System.out.println("Erro ao inserir filme.");
                    }
                    break;

                case 3: // Atualizar
                    System.out.print("Número do filme a atualizar: ");
                    int numAtualizar = sc.nextInt();
                    sc.nextLine();

                    Filme[] todosFilmes = dao.getFilmes();
                    Filme filmAtualizar = null;
                    if (todosFilmes != null) {
                        for (Filme f : todosFilmes) {
                            if (f.getNumero() == numAtualizar) {
                                filmAtualizar = f;
                                break;
                            }
                        }
                    }

                    if (filmAtualizar != null) {
                        System.out.print("Novo titulo (" + filmAtualizar.getTitulo() + "): ");
                        String novoTitulo = sc.nextLine();
                        System.out.print("Novo genero (" + filmAtualizar.getGenero() + "): ");
                        String novoGenero = sc.nextLine();
                        System.out.print("Novo ano (" + filmAtualizar.getAno() + "): ");
                        int novoAno = sc.nextInt();
                        sc.nextLine();

                        filmAtualizar.setTitulo(novoTitulo);
                        filmAtualizar.setGenero(novoGenero);
                        filmAtualizar.setAno(novoAno);

                        dao.atualizarFilme(filmAtualizar);
                        System.out.println("Filme atualizado com sucesso!");
                    } else {
                        System.out.println("Filme não encontrado.");
                    }
                    break;

                case 4: // Excluir
                    System.out.print("Número do filme a excluir: ");
                    int numExcluir = sc.nextInt();
                    sc.nextLine();
                    dao.excluirFilme(numExcluir);
                    System.out.println("Filme excluído com sucesso!");
                    break;

                case 5: // Sair
                    System.out.println("Saindo...");
                    break;

                default:
                    System.out.println("Opção inválida!");
            }

        } while (opcao != 5);

        dao.close();
        sc.close();
    }
}