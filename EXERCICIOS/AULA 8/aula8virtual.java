/* aula8virtual Praticar operadores aritméticos.
Tempo Estimado
15 minutos
Materiais Necessários
• VS Code
• Java JDK
Passo a Passo
Criar duas variáveis inteiras.
Exibir:
• Soma
• Subtração
• Multiplicação
• Divisão*/
public class aula8virtual {
    public static void main(String[] args) {
        int num1 = 10;
        int num2 = 5;

        // Soma
        int soma = num1 + num2;
        System.out.println("Soma: " + soma);

        // Subtração
        int subtracao = num1 - num2;
        System.out.println("Subtração: " + subtracao);

        // Multiplicação
        int multiplicacao = num1 * num2;
        System.out.println("Multiplicação: " + multiplicacao);

        // Divisão
        int divisao = num1 / num2;
        System.out.println("Divisão: " + divisao);
    }
}