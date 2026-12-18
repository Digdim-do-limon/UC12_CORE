import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;
import java.util.Stack;
import java.util.TreeSet;

/*
 * AULA 14 - DESAFIO AVANCADO: CENTRAL OPERACIONAL TECHSTORE
 * Contexto: a empresa deseja centralizar atendimento, historico
 * e catalogo.
 * Requisitos obrigatorios: implementar Queue, Stack, TreeSet e
 * tratamento de excecoes, com o menu:
 *   1 - Adicionar Cliente
 *   2 - Atender Cliente
 *   3 - Registrar Operacao
 *   4 - Mostrar Historico
 *   5 - Mostrar Produtos
 *   0 - Sair
 * Competencias: Queue, Stack, TreeSet, Scanner, conversoes,
 * try, catch e metodos.
 */
public class Aula14DesafioAvancadoCentralOperacional {

    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);

        // Queue: fila de atendimento (FIFO - primeiro a entrar, primeiro a sair)
        Queue<String> fila = new LinkedList<>();

        // Stack: historico de operacoes (LIFO - ultimo a entrar, primeiro a sair)
        Stack<String> historico = new Stack<>();

        // TreeSet: catalogo de produtos ordenado e sem duplicidades
        TreeSet<String> produtos = new TreeSet<>();
        produtos.add("Mouse");
        produtos.add("Teclado");
        produtos.add("Monitor");
        produtos.add("Headset");

        int opcao = -1;

        while (opcao != 0) {
            System.out.println("\n=== CENTRAL OPERACIONAL TECHSTORE ===");
            System.out.println("1 - Adicionar Cliente");
            System.out.println("2 - Atender Cliente");
            System.out.println("3 - Registrar Operacao");
            System.out.println("4 - Mostrar Historico");
            System.out.println("5 - Mostrar Produtos");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opcao: ");

            // Tratamento de excecao: se o usuario digitar letra em vez
            // de numero, avisamos e o sistema continua funcionando.
            try {
                opcao = Integer.parseInt(ler.nextLine());
            } catch (Exception e) {
                System.out.println("Opcao invalida. Digite um numero do menu.");
                opcao = -1;
                continue;
            }

            if (opcao == 1) {
                System.out.print("Nome do cliente: ");
                String cliente = ler.nextLine();
                fila.add(cliente);
                historico.push("Cliente " + cliente + " adicionado a fila");
                System.out.println("Fila atual: " + fila);
            } else if (opcao == 2) {
                if (fila.isEmpty()) {
                    System.out.println("A fila esta vazia, ninguem para atender.");
                } else {
                    String atendido = fila.poll();
                    historico.push("Cliente " + atendido + " atendido");
                    System.out.println("Atendendo: " + atendido);
                    System.out.println("Fila atual: " + fila);
                }
            } else if (opcao == 3) {
                System.out.print("Descreva a operacao: ");
                String operacao = ler.nextLine();
                historico.push(operacao);
                System.out.println("Operacao registrada no historico.");
            } else if (opcao == 4) {
                if (historico.isEmpty()) {
                    System.out.println("Nenhuma operacao registrada ainda.");
                } else {
                    System.out.println("Historico de operacoes: " + historico);
                    System.out.println("Operacao mais recente: " + historico.peek());
                }
            } else if (opcao == 5) {
                System.out.println("Produtos do catalogo (ordenados, sem repetidos):");
                for (String produto : produtos) {
                    System.out.println("- " + produto);
                }
            } else if (opcao == 0) {
                System.out.println("Encerrando a Central Operacional. Ate logo!");
            } else {
                System.out.println("Opcao nao existe no menu.");
            }
        }

        ler.close();
    }
}
