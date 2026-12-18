import java.util.LinkedList;
import java.util.Queue;

/*
 * AULA 14 - EXERCICIOS PRATICOS - BLOCO 01: QUEUE (FILA)
 * Exercicio 01: Adicionar cliente na fila.
 * Exercicio 02: Adicionar tres clientes.
 * Exercicio 03: Exibir fila.
 * Exercicio 04: Atender cliente.
 * Exercicio 05: Exibir fila novamente.
 *
 * Ideia do bloco: Queue = fila, igual a fila do supermercado.
 * Funciona no modelo FIFO (First In, First Out):
 * o primeiro a entrar e o primeiro a sair.
 * Por dentro, a fila e criada com uma LinkedList.
 */
public class Aula14ExerciciosBloco01Queue {

    public static void main(String[] args) {
        // Criando a fila de clientes
        Queue<String> fila = new LinkedList<>();

        // Exercicio 01 - adicionar um cliente com add()
        fila.add("Ana");

        // Exercicio 02 - adicionar mais tres clientes
        fila.add("Carlos");
        fila.add("Maria");
        fila.add("Joao");

        // Exercicio 03 - exibir a fila (na ordem de chegada)
        System.out.println("Fila de atendimento: " + fila);

        // Exercicio 04 - atender um cliente com poll()
        // O poll() remove e devolve quem esta na frente da fila (a Ana).
        String atendido = fila.poll();
        System.out.println("Cliente atendido: " + atendido);

        // Exercicio 05 - exibir a fila novamente, ja sem a Ana
        System.out.println("Fila atualizada: " + fila);
        System.out.println("Clientes aguardando: " + fila.size());
    }
}
