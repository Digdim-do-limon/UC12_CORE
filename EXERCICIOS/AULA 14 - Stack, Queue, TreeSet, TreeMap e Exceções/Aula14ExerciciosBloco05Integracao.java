import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;
import java.util.Stack;
import java.util.TreeSet;

/*
 * AULA 14 - EXERCICIOS PRATICOS - BLOCO 05: INTEGRACAO
 * Exercicio 21: Fila de atendimento.
 * Exercicio 22: Historico de acoes.
 * Exercicio 23: Lista unica de produtos.
 * Exercicio 24: Conversoes seguras.
 * Exercicio 25: Criar menu simples.
 *
 * Ideia do bloco: juntar tudo que a aula ensinou (Queue, Stack,
 * TreeSet e try/catch) num programinha so, com menu.
 */
public class Aula14ExerciciosBloco05Integracao {

    public static void main(String[] args) {
        // Exercicio 21 - fila de atendimento (Queue / FIFO)
        Queue<String> fila = new LinkedList<>();

        // Exercicio 22 - historico de acoes (Stack / LIFO)
        Stack<String> historico = new Stack<>();

        // Exercicio 23 - lista unica de produtos (TreeSet: ordenada, sem repetir)
        TreeSet<String> produtos = new TreeSet<>();
        produtos.add("Mouse");
        produtos.add("Teclado");
        produtos.add("Mouse"); // repetido: ignorado pelo TreeSet
        produtos.add("Monitor");

        Scanner ler = new Scanner(System.in);
        int opcao = -1;

        // Exercicio 25 - menu simples que repete ate o usuario sair
        while (opcao != 0) {
            System.out.println("\n=== MENU ===");
            System.out.println("1 - Adicionar cliente na fila");
            System.out.println("2 - Atender cliente");
            System.out.println("3 - Mostrar historico de acoes");
            System.out.println("4 - Mostrar produtos (lista unica)");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opcao: ");

            // Exercicio 24 - conversao segura: se digitar letra no lugar
            // do numero, o try/catch avisa e o programa nao quebra.
            try {
                opcao = Integer.parseInt(ler.nextLine());
            } catch (Exception e) {
                System.out.println("Opcao invalida. Digite um numero do menu.");
                opcao = -1;
                continue; // volta para o inicio do menu
            }

            if (opcao == 1) {
                System.out.print("Nome do cliente: ");
                String cliente = ler.nextLine();
                fila.add(cliente);
                historico.push("Cliente " + cliente + " entrou na fila");
                System.out.println("Fila atual: " + fila);
            } else if (opcao == 2) {
                if (fila.isEmpty()) {
                    System.out.println("A fila esta vazia, ninguem para atender.");
                } else {
                    String atendido = fila.poll();
                    historico.push("Cliente " + atendido + " foi atendido");
                    System.out.println("Atendendo: " + atendido);
                    System.out.println("Fila atual: " + fila);
                }
            } else if (opcao == 3) {
                System.out.println("Historico de acoes: " + historico);
            } else if (opcao == 4) {
                System.out.println("Produtos (ordenados, sem repetidos): " + produtos);
            } else if (opcao == 0) {
                System.out.println("Encerrando o programa. Ate logo!");
            } else {
                System.out.println("Opcao nao existe no menu.");
            }
        }

        ler.close();
    }
}
