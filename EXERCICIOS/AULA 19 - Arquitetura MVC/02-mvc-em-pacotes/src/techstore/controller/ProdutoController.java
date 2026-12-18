/*
 * AULA 19 - EXERCÍCIOS PRÁTICOS 16 E 17 + DESAFIO INTERMEDIÁRIO
 *
 * Papel no MVC: CONTROLLER (pacote techstore.controller). Coordena os
 * casos de uso de produto: consultar estoque e registrar venda. A regra
 * "pode vender?" continua no Produto (Model); a exibição continua na
 * ProdutoView. O Controller só faz a ponte entre os dois.
 */
package techstore.controller;

import techstore.model.Produto;
import techstore.view.ProdutoView;

public class ProdutoController {

    private Produto produto;
    private ProdutoView view;

    public ProdutoController(Produto produto, ProdutoView view) {
        this.produto = produto;
        this.view = view;
    }

    // Caso de uso: consultar o estoque atual.
    public void consultarEstoque() {
        view.mostrarProduto(produto);
    }

    // Caso de uso: registrar uma venda (válida ou recusada pelo Model).
    public void registrarVenda(int quantidade) {
        boolean realizada = produto.vender(quantidade);
        view.mostrarMensagem(realizada
                ? "Venda de " + quantidade + " unidade(s) realizada."
                : "Venda recusada: quantidade inválida ou acima do estoque.");
        view.mostrarProduto(produto);
    }
}
