/*
 * AULA 18 - Clean Code: organização, legibilidade e refatoração
 * Desafio avançado (opcional): auditoria de qualidade TechStore.
 *
 * Enunciado resumido: preparar um módulo com classes e collections
 * (Aulas 15 a 17) para manutenção futura, priorizando pelo menos cinco
 * melhorias e demonstrando preservação do comportamento por testes.
 * Sem MVC: isso é assunto da Aula 19.
 *
 * Cinco melhorias priorizadas e aplicadas neste módulo:
 * 1. Nomes do domínio em classes, métodos e variáveis (nada de x, a, b).
 * 2. Constante ESTOQUE_MINIMO nomeada, sem número mágico repetido
 *    (fica em ProdutoRefatorado, junto da regra).
 * 3. Sem setters livres: estoque só muda por baixarEstoque(), com validação.
 * 4. Responsabilidades separadas: ProdutoRefatorado cuida das próprias
 *    regras; este módulo só coordena lista, contagens e relatório.
 * 5. Comentários que explicam o PORQUÊ das decisões, sem repetir o código.
 *
 * Decisão rejeitada: criar uma classe utilitária gigante com todos os
 * cálculos de estoque. Foi rejeitada porque espalharia as regras longe dos
 * dados do produto e viraria um novo "método extenso" disfarçado.
 */
import java.util.ArrayList;

public class ModuloEstoqueRefatorado {

    // Conta quantos produtos precisam de reposição urgente.
    public static int contarProdutosCriticos(ArrayList<ProdutoRefatorado> produtos) {
        int totalCriticos = 0;
        for (ProdutoRefatorado produto : produtos) {
            if (produto.estaSemEstoque() || produto.estaEmEstoqueCritico()) {
                totalCriticos++;
            }
        }
        return totalCriticos;
    }

    // Soma o valor parado em estoque de todos os produtos.
    public static double calcularValorTotalEmEstoque(ArrayList<ProdutoRefatorado> produtos) {
        double valorTotal = 0;
        for (ProdutoRefatorado produto : produtos) {
            valorTotal += produto.valorEmEstoque();
        }
        return valorTotal;
    }

    public static void exibirRelatorio(ArrayList<ProdutoRefatorado> produtos) {
        System.out.println("===== RELATORIO DE ESTOQUE =====");
        for (ProdutoRefatorado produto : produtos) {
            System.out.println("- " + produto.apresentar());
        }
        System.out.println("Produtos sem estoque ou criticos: "
                + contarProdutosCriticos(produtos));
        System.out.println("Valor total em estoque: R$ "
                + String.format("%.2f", calcularValorTotalEmEstoque(produtos)));
    }

    // Exibição separada da regra: baixarEstoque decide, aqui só imprime.
    public static void exibirTentativaVenda(ProdutoRefatorado produto, int quantidadeVendida) {
        String resultado;
        if (produto.baixarEstoque(quantidadeVendida)) {
            resultado = "PERMITIDA";
        } else {
            resultado = "NEGADA";
        }
        System.out.println("Venda de " + quantidadeVendida + " un. do "
                + produto.getNome() + ": " + resultado);
    }

    public static void main(String[] args) {
        ArrayList<ProdutoRefatorado> produtos = new ArrayList<>();
        produtos.add(new ProdutoRefatorado("Mouse gamer", 149.90, 0));
        produtos.add(new ProdutoRefatorado("Teclado mecanico", 299.90, 5));
        produtos.add(new ProdutoRefatorado("Monitor 24 polegadas", 899.90, 20));

        exibirRelatorio(produtos);

        // Testes de preservação: venda válida baixa o estoque; venda maior
        // que o estoque e venda de quantidade zero são negadas sem alterar
        // nada, como nas regras originais do EstoqueAntes/EstoqueDepois.
        System.out.println("\n===== TESTES DE VENDA =====");
        ProdutoRefatorado monitor = produtos.get(2);
        exibirTentativaVenda(monitor, 3);
        exibirTentativaVenda(monitor, 25);
        exibirTentativaVenda(monitor, 0);
        System.out.println("Estoque do Monitor apos os testes: "
                + monitor.getQuantidadeEmEstoque() + " un.");
    }
}
