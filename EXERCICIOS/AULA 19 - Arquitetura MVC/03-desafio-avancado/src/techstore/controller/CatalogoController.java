/*
 * AULA 19 - DESAFIO AVANÇADO
 *
 * Papel no MVC: CONTROLLER. Coordena consultar o catálogo e registrar
 * venda pelo nome do produto: busca no DAO, pede ao Model para aplicar
 * a regra vender() e manda a View apresentar. Produto inexistente e
 * quantidade inválida são tratados com exceção/mensagem, sem quebrar
 * o programa (tratamento de exceções pedido no desafio).
 */
package techstore.controller;

import techstore.dao.ProdutoDao;
import techstore.model.Produto;
import techstore.view.CatalogoView;

public class CatalogoController {

    private ProdutoDao dao;
    private CatalogoView view;

    public CatalogoController(ProdutoDao dao, CatalogoView view) {
        this.dao = dao;
        this.view = view;
    }

    public void consultarCatalogo() {
        view.mostrarCatalogo(dao.listarTodos());
    }

    public void registrarVenda(String nomeProduto, int quantidade) {
        try {
            Produto produto = dao.buscarPorNome(nomeProduto);
            if (produto == null) {
                throw new IllegalArgumentException(
                        "Produto não encontrado: " + nomeProduto);
            }

            boolean realizada = produto.vender(quantidade);
            view.mostrarMensagem(realizada
                    ? "Venda realizada: " + quantidade + "x " + produto.getNome()
                            + " (estoque restante: " + produto.getEstoque() + ")"
                    : "Venda recusada para " + produto.getNome()
                            + ": quantidade inválida ou acima do estoque ("
                            + produto.getEstoque() + ").");
        } catch (IllegalArgumentException erro) {
            // Erro tratado: avisa pela View e o programa continua.
            view.mostrarMensagem("Erro: " + erro.getMessage());
        }
    }
}
