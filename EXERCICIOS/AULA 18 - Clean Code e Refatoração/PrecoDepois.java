/*
 * AULA 18 - Clean Code: organização, legibilidade e refatoração
 * Exemplo 13.1 do material (versão DEPOIS) + exercícios práticos 9, 10, 13 e 17.
 *
 * Enunciado resumido: a mesma regra do PrecoAntes, refatorada:
 * - variáveis com nomes do domínio (exercício 9);
 * - método com nome que expressa a finalidade (exercício 10);
 * - cálculo extraído para método reutilizável e testável (exercício 13).
 * O comportamento não mudou: 200 com 10% de desconto continua R$ 180,00.
 * Refatorar é melhorar a estrutura SEM mudar o resultado observável.
 */
public class PrecoDepois {

    // Método extraído: a regra de desconto agora tem nome, parâmetros
    // significativos e pode ser chamada de qualquer lugar.
    public static double calcularPrecoComDesconto(double precoOriginal, double taxaDesconto) {
        return precoOriginal * (1 - taxaDesconto);
    }

    // Exercício 17: duas regras PARECIDAS que NÃO devem ser unificadas.
    // Desconto promocional (campanha, muda toda semana) e desconto de
    // fidelidade (regra fixa do programa de clientes) hoje são só uma
    // porcentagem, mas evoluem por motivos diferentes. Se unificássemos em
    // um método só, mudar a campanha poderia quebrar a fidelidade. Duplicação
    // perigosa é a da MESMA regra; regras diferentes podem ficar separadas.
    public static double calcularPrecoPromocional(double precoOriginal) {
        double taxaCampanha = 0.10;
        return calcularPrecoComDesconto(precoOriginal, taxaCampanha);
    }

    public static double calcularPrecoFidelidade(double precoOriginal) {
        double taxaClienteFiel = 0.05;
        return calcularPrecoComDesconto(precoOriginal, taxaClienteFiel);
    }

    public static void main(String[] args) {
        // Mesmo caso de teste do PrecoAntes: resultado idêntico.
        double precoFinal = calcularPrecoComDesconto(200.0, 0.10);
        System.out.println("Preco final: R$ " + String.format("%.2f", precoFinal));

        System.out.println("Preco promocional: R$ "
                + String.format("%.2f", calcularPrecoPromocional(200.0)));
        System.out.println("Preco fidelidade: R$ "
                + String.format("%.2f", calcularPrecoFidelidade(200.0)));
    }
}
