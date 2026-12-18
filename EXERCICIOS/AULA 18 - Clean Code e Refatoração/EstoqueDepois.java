/*
 * AULA 18 - Clean Code: organização, legibilidade e refatoração
 * Desafio intermediário + atividade integradora 17.2: versão DEPOIS.
 *
 * Melhorias aplicadas (pelo menos três, como pede o desafio):
 * 1. Nomes do domínio: quantidadeEmEstoque, quantidadeVendida (ex. 9 e 10).
 * 2. Constante de negócio nomeada: ESTOQUE_MINIMO no lugar do número
 *    mágico 5 repetido (exercício 11). Se a regra mudar, muda num lugar só.
 * 3. Regra de classificação extraída para classificarEstoque(), sem
 *    duplicação (exercício 13).
 * 4. Validação separada da exibição: podeVender() só decide, quem imprime
 *    é exibirTentativaVenda() (exercício 14).
 * 5. Condição simplificada com retorno antecipado em podeVender()
 *    (exercícios 15 e 16, exemplo 13.2 do material).
 *
 * Comportamento preservado: os mesmos casos de teste do EstoqueAntes
 * (zero, limite mínimo, suficiente, venda válida/inválida) imprimem
 * exatamente as mesmas linhas.
 */
public class EstoqueDepois {

    // Constante de negócio: UPPER_SNAKE_CASE, como manda a convenção Java.
    private static final int ESTOQUE_MINIMO = 5;

    // Regra de classificação em um lugar só. Retorno antecipado deixa o
    // caminho de leitura direto, sem if aninhado.
    public static String classificarEstoque(int quantidadeEmEstoque) {
        if (quantidadeEmEstoque == 0) {
            return "SEM ESTOQUE";
        }
        if (quantidadeEmEstoque <= ESTOQUE_MINIMO) {
            return "ESTOQUE CRITICO";
        }
        return "ESTOQUE OK";
    }

    // Validação isolada: retorna false para quantidade não positiva ou
    // maior que o estoque (exemplo 13.2 do material).
    public static boolean podeVender(int quantidadeEmEstoque, int quantidadeVendida) {
        if (quantidadeVendida <= 0) {
            return false;
        }
        if (quantidadeVendida > quantidadeEmEstoque) {
            return false;
        }
        return true;
    }

    // Exibição separada da regra: este método só formata a linha.
    public static void exibirClassificacao(String nomeProduto, int quantidadeEmEstoque) {
        System.out.println(nomeProduto + " (estoque " + quantidadeEmEstoque + "): "
                + classificarEstoque(quantidadeEmEstoque));
    }

    public static void exibirTentativaVenda(String nomeProduto, int quantidadeEmEstoque,
                                             int quantidadeVendida) {
        String resultado;
        if (podeVender(quantidadeEmEstoque, quantidadeVendida)) {
            resultado = "PERMITIDA";
        } else {
            resultado = "NEGADA";
        }
        System.out.println("Venda de " + quantidadeVendida + " un. do "
                + nomeProduto + ": " + resultado);
    }

    public static void main(String[] args) {
        int estoqueMouse = 0;
        int estoqueTeclado = 5;
        int estoqueMonitor = 20;

        // Mesmos casos de teste registrados antes da refatoração.
        exibirClassificacao("Mouse", estoqueMouse);
        exibirClassificacao("Teclado", estoqueTeclado);
        exibirClassificacao("Monitor", estoqueMonitor);

        exibirTentativaVenda("Monitor", estoqueMonitor, 3);
        exibirTentativaVenda("Monitor", estoqueMonitor, 25);
        exibirTentativaVenda("Monitor", estoqueMonitor, 0);
        exibirTentativaVenda("Mouse", estoqueMouse, 1);
    }
}
