/*
 * AULA 19 - EXERCÍCIOS PRÁTICOS 16 E 17 + DESAFIO INTERMEDIÁRIO
 *
 * Papel no MVC: VIEW textual (pacote techstore.view). Apresenta o
 * produto e as mensagens da venda. Recebe os dados já prontos do
 * Controller e só formata a exibição: não decide regra nenhuma.
 * Na Aula 20 esta mesma responsabilidade passa para uma janela Swing,
 * sem precisar mexer no Model.
 */
package techstore.view;

import techstore.model.Produto;

public class ProdutoView {

    public void mostrarMensagem(String mensagem) {
        System.out.println(mensagem);
    }

    // Consulta de estoque: a View formata, quem buscou o produto foi o Controller.
    public void mostrarProduto(Produto produto) {
        System.out.println("Produto: " + produto.getNome());
        System.out.printf("Preço: R$ %.2f%n", produto.getPreco());
        System.out.println("Estoque: " + produto.getEstoque() + " unidade(s)");
    }
}
