import java.util.Scanner;

/*
 * AULA 13 - EXERCICIOS PRATICOS - BLOCO 02: CONVERSOES
 * Exercicio 06: Converter "25" para inteiro.
 * Exercicio 07: Converter "150.90" para double.
 * Exercicio 08: Converter 30 para String.
 * Exercicio 09: Converter 99.8 para int.
 * Exercicio 10: Solicitar um numero como texto e converter para inteiro.
 *
 * Ideia do bloco: o Scanner le texto; para calcular, precisamos converter.
 * Texto -> numero: parse. Numero -> texto: String.valueOf.
 * Double -> int: casting (a parte decimal e descartada).
 */
public class Aula13ExerciciosBloco02Conversoes {

    public static void main(String[] args) {
        // Exercicio 06 - texto "25" para inteiro (parse)
        String idadeTexto = "25";
        int idade = Integer.parseInt(idadeTexto);
        System.out.println("Ex06 - inteiro: " + idade);

        // Exercicio 07 - texto "150.90" para double (parse)
        // No codigo o decimal usa ponto: "150.90"
        String precoTexto = "150.90";
        double preco = Double.parseDouble(precoTexto);
        System.out.println("Ex07 - double: " + preco);

        // Exercicio 08 - inteiro 30 para String
        int numero = 30;
        String numeroTexto = String.valueOf(numero);
        System.out.println("Ex08 - String: " + numeroTexto);

        // Exercicio 09 - double 99.8 para int (casting explicito)
        // O resultado e 99: a parte decimal e descartada, nao arredonda.
        double valor = 99.8;
        int valorInteiro = (int) valor;
        System.out.println("Ex09 - int apos casting: " + valorInteiro);

        // Exercicio 10 - pedir um numero como texto e converter
        // Este e o fluxo profissional da aula: Scanner -> String -> conversao
        Scanner ler = new Scanner(System.in);
        System.out.print("Ex10 - Digite um numero inteiro: ");
        String digitado = ler.nextLine();              // chega como texto
        int convertido = Integer.parseInt(digitado);   // vira numero
        System.out.println("Numero convertido: " + convertido);
        System.out.println("O dobro dele e: " + (convertido * 2));

        ler.close();
    }
}
