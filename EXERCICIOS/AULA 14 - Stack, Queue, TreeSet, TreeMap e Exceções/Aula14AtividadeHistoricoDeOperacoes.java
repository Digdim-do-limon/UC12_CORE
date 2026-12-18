import java.util.Stack;

/*
 * AULA 14 - ATIVIDADE INTEGRADORA 02: HISTORICO DE OPERACOES
 * Objetivo: Implementar Stack.
 * Requisitos: registrar Login, Cadastro, Exclusao e Alteracao.
 * Evidencia esperada: historico funcional.
 *
 * A pilha guarda a operacao mais recente no topo. Por isso ela e
 * usada em historico de navegacao e no "desfazer" (Ctrl+Z):
 * a ultima acao feita e a primeira que pode ser desfeita.
 */
public class Aula14AtividadeHistoricoDeOperacoes {

    public static void main(String[] args) {
        Stack<String> historico = new Stack<>();

        // Registrando as operacoes pedidas (push coloca no topo)
        historico.push("Login");
        historico.push("Cadastro");
        historico.push("Exclusao");
        historico.push("Alteracao");

        // Exibindo o historico completo
        System.out.println("Historico de operacoes: " + historico);
        System.out.println("Total de operacoes: " + historico.size());

        // A operacao mais recente e a que esta no topo
        System.out.println("Operacao mais recente (topo): " + historico.peek());

        // Desfazendo a ultima operacao (pop remove o topo)
        String desfeita = historico.pop();
        System.out.println("Desfazendo a ultima operacao: " + desfeita);
        System.out.println("Historico apos desfazer: " + historico);
    }
}
