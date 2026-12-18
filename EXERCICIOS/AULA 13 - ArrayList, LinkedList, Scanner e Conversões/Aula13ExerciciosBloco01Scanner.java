import java.util.Scanner;

/*
 * AULA 13 - EXERCICIOS PRATICOS - BLOCO 01: SCANNER
 * Exercicio 01: Solicite o nome do usuario e exiba na tela.
 * Exercicio 02: Solicite idade e exiba a informacao.
 * Exercicio 03: Solicite cidade e profissao.
 * Exercicio 04: Solicite o nome de um produto.
 * Exercicio 05: Solicite o preco de um produto.
 *
 * Ideia do bloco: ate aqui os dados eram fixos no codigo. Com o Scanner,
 * quem informa os dados e o usuario, durante a execucao do programa.
 */
public class Aula13ExerciciosBloco01Scanner {

    public static void main(String[] args) {
        // Scanner ligado ao teclado (System.in)
        Scanner ler = new Scanner(System.in);

        // Exercicio 01 - nome do usuario (texto: nextLine)
        System.out.print("Digite seu nome: ");
        String nome = ler.nextLine();
        System.out.println("Nome: " + nome);

        // Exercicio 02 - idade (numero inteiro: nextInt)
        System.out.print("Digite sua idade: ");
        int idade = ler.nextInt();
        ler.nextLine(); // consome o Enter que sobrou depois do nextInt
        System.out.println("Idade: " + idade);

        // Exercicio 03 - cidade e profissao (dois textos)
        System.out.print("Digite sua cidade: ");
        String cidade = ler.nextLine();
        System.out.print("Digite sua profissao: ");
        String profissao = ler.nextLine();
        System.out.println("Cidade: " + cidade + " | Profissao: " + profissao);

        // Exercicio 04 - nome de um produto
        System.out.print("Digite o nome de um produto: ");
        String produto = ler.nextLine();
        System.out.println("Produto: " + produto);

        // Exercicio 05 - preco de um produto (numero decimal: nextDouble)
        // Obs.: dependendo da configuracao do computador, o decimal pode
        // ser digitado com virgula (ex.: 49,90).
        System.out.print("Digite o preco do produto: ");
        double preco = ler.nextDouble();
        System.out.println("Preco: R$ " + preco);

        // Boa pratica da aula: fechar o Scanner ao final
        ler.close();
    }
}
