import TDA.Fila;
import TDA.Lista;
import TDA.Pilha;

import java.util.Scanner;

public class Interativo {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Lista lista = new Lista();
        Pilha pilha = new Pilha();
        Fila fila = new Fila();

        int opcaoGeral;

        do {
            System.out.println("\n==============================");
            System.out.println("     MENU  - TDA     ");
            System.out.println("==============================");
            System.out.println("1 - Testar Lista");
            System.out.println("2 - Testar Pilha");
            System.out.println("3 - Testar Fila");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");
            opcaoGeral = sc.nextInt();

            switch (opcaoGeral) {
                case 1 -> testarLista(sc, lista);
                case 2 -> testarPilha(sc, pilha);
                case 3 -> testarFila(sc, fila);
                case 0 -> System.out.println("Encerrando o programa...");
                default -> System.out.println("Opção inválida!");
            }

        } while (opcaoGeral != 0);

        sc.close();
    }

    // ---------- MENU LISTA ----------
    private static void testarLista(Scanner sc, Lista lista) {
        int opcao;
        do {
            System.out.println("\n--- MENU LISTA ---");
            System.out.println("1 - Inserir elemento");
            System.out.println("2 - Mostrar elementos");
            System.out.println("0 - Voltar");
            System.out.print("Escolha: ");
            opcao = sc.nextInt();

            switch (opcao) {
                case 1 -> {
                    System.out.print("Digite um valor inteiro: ");
                    int valor = sc.nextInt();
                    lista.inserir(valor);
                }
                case 2 -> lista.mostrar();
                case 0 -> System.out.println("Voltando ao menu principal...");
                default -> System.out.println("Opção inválida!");
            }
        } while (opcao != 0);
    }

    // ---------- MENU PILHA ----------
    private static void testarPilha(Scanner sc, Pilha pilha) {
        int opcao;
        do {
            System.out.println("\n--- MENU PILHA ---");
            System.out.println("1 - Empilhar");
            System.out.println("2 - Desempilhar");
            System.out.println("3 - Mostrar pilha");
            System.out.println("0 - Voltar");
            System.out.print("Escolha: ");
            opcao = sc.nextInt();

            switch (opcao) {
                case 1 -> {
                    System.out.print("Digite um valor inteiro: ");
                    int valor = sc.nextInt();
                    pilha.empilhar(valor);
                }
                case 2 -> pilha.desempilhar();
                case 3 -> pilha.mostrar();
                case 0 -> System.out.println("Voltando ao menu principal...");
                default -> System.out.println("Opção inválida!");
            }
        } while (opcao != 0);
    }

    // ---------- MENU FILA ----------
    private static void testarFila(Scanner sc, Fila fila) {
        int opcao;
        do {
            System.out.println("\n--- MENU FILA ---");
            System.out.println("1 - Enfileirar");
            System.out.println("2 - Desenfileirar");
            System.out.println("3 - Mostrar fila");
            System.out.println("0 - Voltar");
            System.out.print("Escolha: ");
            opcao = sc.nextInt();

            switch (opcao) {
                case 1 -> {
                    System.out.print("Digite um valor inteiro: ");
                    int valor = sc.nextInt();
                    fila.enfileirar(valor);
                }
                case 2 -> fila.desenfileirar();
                case 3 -> fila.mostrar();
                case 0 -> System.out.println("Voltando ao menu principal...");
                default -> System.out.println("Opção inválida!");
            }
        } while (opcao != 0);
    }
}