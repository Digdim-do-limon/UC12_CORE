import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

/*
 * AULA 14 - ATIVIDADE INTEGRADORA 01: FILA DE ATENDIMENTO TECHSTORE
 * Objetivo: Implementar Queue.
 * Requisitos:
 *   - Cadastrar clientes.
 *   - Exibir fila.
 *   - Atender clientes.
 * Evidencia esperada: fila funcional.
 *
 * O cadastro vai ate o usuario digitar "sair". Depois, os clientes
 * sao atendidos um a um, na ordem de chegada (FIFO).
 */
public class Aula14AtividadeFilaDeAtendimento {

    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        Queue<String> fila = new LinkedList<>();

        // Cadastro de clientes ate digitar "sair"
        while (true) {
            System.out.print("Digite o nome do cliente (ou 'sair' para encerrar): ");
            String cliente = ler.nextLine();

            if (cliente.equalsIgnoreCase("sair")) {
                break;
            }
            fila.add(cliente);
        }

        // Exibir a fila cadastrada
        System.out.println("\nFila de atendimento: " + fila);
        System.out.println("Total de clientes na fila: " + fila.size());

        // Atender os clientes um a um (poll tira quem esta na frente)
        System.out.println("\nIniciando o atendimento:");
        while (!fila.isEmpty()) {
            String atendido = fila.poll();
            System.out.println("Atendendo: " + atendido);
            System.out.println("Fila restante: " + fila);
        }

        System.out.println("Todos os clientes foram atendidos.");
        ler.close();
    }
}
