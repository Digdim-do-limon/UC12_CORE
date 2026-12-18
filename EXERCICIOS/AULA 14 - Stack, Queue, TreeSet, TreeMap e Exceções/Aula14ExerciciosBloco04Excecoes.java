import java.util.Scanner;

/*
 * AULA 14 - EXERCICIOS PRATICOS - BLOCO 04: EXCECOES
 * Exercicio 16: Converter "100".
 * Exercicio 17: Converter "ABC".
 * Exercicio 18: Criar Try/Catch.
 * Exercicio 19: Solicitar numero via Scanner.
 * Exercicio 20: Exibir mensagem amigavel.
 *
 * Ideia do bloco: excecao e um erro durante a execucao (ex.: o usuario
 * digita "ABC" onde o programa espera um numero). Sem tratamento, o
 * programa encerra. Com try/catch, ele avisa o erro e continua.
 * O finally sempre executa, com erro ou sem erro.
 */
public class Aula14ExerciciosBloco04Excecoes {

    public static void main(String[] args) {
        // Exercicio 16 - converter "100" (funciona, e um numero valido)
        int numero = Integer.parseInt("100");
        System.out.println("Ex16 - convertido: " + numero);

        // Exercicios 17 e 18 - converter "ABC" dentro de try/catch
        // Sem o try/catch, essa conversao derrubaria o programa com
        // NumberFormatException (erro de conversao).
        try {
            int invalido = Integer.parseInt("ABC");
            System.out.println("Ex17 - convertido: " + invalido);
        } catch (Exception e) {
            System.out.println("Ex17/18 - Erro detectado: \"ABC\" nao e um numero.");
        } finally {
            // O finally sempre roda, dando erro ou nao
            System.out.println("Ex18 - Fim do processamento da conversao.");
        }

        // Exercicios 19 e 20 - pedir numero ao usuario e tratar o erro
        // com uma mensagem amigavel (sem mostrar o erro tecnico)
        Scanner ler = new Scanner(System.in);
        System.out.print("Ex19 - Digite um numero inteiro: ");
        String digitado = ler.nextLine();

        try {
            int valor = Integer.parseInt(digitado);
            System.out.println("Voce digitou o numero: " + valor);
        } catch (Exception e) {
            System.out.println("Ex20 - Valor invalido. Digite apenas numeros, por favor.");
        }

        ler.close();
    }
}
