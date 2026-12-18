import java.util.Stack;

/*
 * AULA 14 - EXERCICIOS PRATICOS - BLOCO 02: STACK (PILHA)
 * Exercicio 06: Registrar operacao.
 * Exercicio 07: Registrar cinco operacoes.
 * Exercicio 08: Exibir topo.
 * Exercicio 09: Remover topo.
 * Exercicio 10: Exibir pilha atual.
 *
 * Ideia do bloco: Stack = pilha, igual a uma pilha de livros.
 * Funciona no modelo LIFO (Last In, First Out):
 * o ultimo a entrar e o primeiro a sair, sempre pelo topo.
 * E a estrutura do historico de navegacao e do "desfazer" (Ctrl+Z).
 */
public class Aula14ExerciciosBloco02Stack {

    public static void main(String[] args) {
        // Criando a pilha de historico de operacoes
        Stack<String> historico = new Stack<>();

        // Exercicio 06 - registrar uma operacao com push() (entra no topo)
        historico.push("Login");

        // Exercicio 07 - registrar mais operacoes (total de cinco)
        historico.push("Cadastro de produto");
        historico.push("Alteracao de preco");
        historico.push("Cadastro de cliente");
        historico.push("Exclusao de produto");

        // Exercicio 08 - exibir o topo com peek() (olha sem remover)
        System.out.println("Operacao no topo: " + historico.peek());

        // Exercicio 09 - remover o topo com pop()
        // Sai a ultima operacao registrada: "Exclusao de produto".
        String removida = historico.pop();
        System.out.println("Operacao removida do topo: " + removida);

        // Exercicio 10 - exibir a pilha atual
        System.out.println("Historico atual: " + historico);
        System.out.println("Quantidade de operacoes: " + historico.size());
    }
}
