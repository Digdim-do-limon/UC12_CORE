import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

/*
 * AULA 14 - DESAFIO INTERMEDIARIO: SISTEMA DE ATENDIMENTO TECHSTORE
 * Contexto: a TechStore precisa controlar a ordem de atendimento
 * dos clientes.
 * Objetivo: criar um sistema de fila.
 * Requisitos obrigatorios:
 *   - Cadastrar clientes.
 *   - Exibir fila.
 *   - Atender cliente.
 *   - Atualizar fila.
 * Competencias: Queue, Scanner, metodos, repeticoes e condicionais.
 *
 * Diferente da atividade 01 (que cadastra tudo e depois atende),
 * aqui o menu permite cadastrar e atender na ordem que o usuario
 * quiser, vendo a fila atualizada a cada acao.
 */
public class Aula14DesafioIntermediarioSistemaDeAtendimento {

    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        Queue<String> fila = new LinkedList<>();
        int opcao = -1;

        while (opcao != 0) {
            System.out.println("\n=== SISTEMA DE ATENDIMENTO TECHSTORE ===");
            System.out.println("1 - Cadastrar cliente");
            System.out.println("2 - Exibir fila");
            System.out.println("3 - Atender cliente");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opcao: ");

            // Conversao segura da opcao (try/catch da aula)
            try {
                opcao = Integer.parseInt(ler.nextLine());
            } catch (Exception e) {
                System.out.println("Opcao invalida. Digite um numero do menu.");
                opcao = -1;
                continue;
            }

            if (opcao == 1) {
                // Cadastrar cliente: entra no fim da fila
                System.out.print("Nome do cliente: ");
                String cliente = ler.nextLine();
                fila.add(cliente);
                System.out.println(cliente + " entrou na fila. Posicao: " + fila.size());
            } else if (opcao == 2) {
                // Exibir fila
                if (fila.isEmpty()) {
                    System.out.println("A fila esta vazia.");
                } else {
                    System.out.println("Fila atual (ordem de atendimento): " + fila);
                }
            } else if (opcao == 3) {
                // Atender cliente e atualizar a fila
                if (fila.isEmpty()) {
                    System.out.println("Nao ha clientes na fila para atender.");
                } else {
                    String atendido = fila.poll();
                    System.out.println("Atendendo: " + atendido);
                    System.out.println("Fila atualizada: " + fila);
                }
            } else if (opcao == 0) {
                System.out.println("Encerrando o sistema de atendimento.");
            } else {
                System.out.println("Opcao nao existe no menu.");
            }
        }

        ler.close();
    }
}
