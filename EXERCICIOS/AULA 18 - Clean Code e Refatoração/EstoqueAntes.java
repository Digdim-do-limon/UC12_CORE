/*
 * AULA 18 - Clean Code: organização, legibilidade e refatoração
 * Desafio intermediário + atividade integradora 17.2: versão ANTES da
 * refatoração do módulo de estoque.
 *
 * Enunciado resumido: este módulo foi feito às pressas para uma campanha.
 * Ele acerta os resultados, mas concentra tudo no main, usa nomes
 * genéricos (a, b, x), repete a regra de classificação três vezes, repete
 * o número mágico 5 e mistura validação com exibição. Se a regra de
 * estoque crítico mudar, é preciso caçar todas as cópias — e é fácil
 * esquecer uma.
 *
 * Os casos de teste abaixo (estoque zero, limite mínimo, quantidade
 * suficiente, venda válida e inválida) foram registrados ANTES da
 * refatoração (exercício 19). O EstoqueDepois executa os MESMOS casos e
 * precisa imprimir exatamente as mesmas linhas (exercício 20).
 */
public class EstoqueAntes {
    public static void main(String[] args) {

        // Classificação repetida para cada produto, com if aninhado.
        int a = 0;
        if (a == 0) {
            System.out.println("Mouse (estoque " + a + "): SEM ESTOQUE");
        } else {
            if (a <= 5) {
                System.out.println("Mouse (estoque " + a + "): ESTOQUE CRITICO");
            } else {
                System.out.println("Mouse (estoque " + a + "): ESTOQUE OK");
            }
        }

        int b = 5;
        if (b == 0) {
            System.out.println("Teclado (estoque " + b + "): SEM ESTOQUE");
        } else {
            if (b <= 5) {
                System.out.println("Teclado (estoque " + b + "): ESTOQUE CRITICO");
            } else {
                System.out.println("Teclado (estoque " + b + "): ESTOQUE OK");
            }
        }

        int x = 20;
        if (x == 0) {
            System.out.println("Monitor (estoque " + x + "): SEM ESTOQUE");
        } else {
            if (x <= 5) {
                System.out.println("Monitor (estoque " + x + "): ESTOQUE CRITICO");
            } else {
                System.out.println("Monitor (estoque " + x + "): ESTOQUE OK");
            }
        }

        // Validação de venda repetida, misturada com a exibição.
        int q = 3;
        if (q > 0 && q <= x) {
            System.out.println("Venda de " + q + " un. do Monitor: PERMITIDA");
        } else {
            System.out.println("Venda de " + q + " un. do Monitor: NEGADA");
        }

        q = 25;
        if (q > 0 && q <= x) {
            System.out.println("Venda de " + q + " un. do Monitor: PERMITIDA");
        } else {
            System.out.println("Venda de " + q + " un. do Monitor: NEGADA");
        }

        q = 0;
        if (q > 0 && q <= x) {
            System.out.println("Venda de " + q + " un. do Monitor: PERMITIDA");
        } else {
            System.out.println("Venda de " + q + " un. do Monitor: NEGADA");
        }

        q = 1;
        if (q > 0 && q <= a) {
            System.out.println("Venda de " + q + " un. do Mouse: PERMITIDA");
        } else {
            System.out.println("Venda de " + q + " un. do Mouse: NEGADA");
        }
    }
}
