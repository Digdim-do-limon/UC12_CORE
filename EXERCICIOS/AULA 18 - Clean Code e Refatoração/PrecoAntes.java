/*
 * AULA 18 - Clean Code: organização, legibilidade e refatoração
 * Exemplo 13.1 do material (versão ANTES) + exercícios práticos 9 e 10.
 *
 * Enunciado resumido: este cálculo de preço com desconto FUNCIONA, mas os
 * nomes x, y e z não dizem nada. Quem lê precisa adivinhar o que cada
 * variável significa, e a regra fica presa dentro do main, sem poder ser
 * reutilizada nem testada separadamente.
 *
 * Compare com PrecoDepois.java: mesmo resultado, intenção explícita.
 */
public class PrecoAntes {
    public static void main(String[] args) {
        double x = 200.0;
        double y = 0.10;
        double z = x - x * y;
        System.out.println("Preco final: R$ " + String.format("%.2f", z));
    }
}
