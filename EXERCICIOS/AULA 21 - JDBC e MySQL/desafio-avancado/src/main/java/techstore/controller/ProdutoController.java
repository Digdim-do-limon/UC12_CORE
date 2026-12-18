/*
 * AULA 21 - DESAFIO AVANÇADO: CATÁLOGO PERSISTENTE COM DAO
 *
 * Papel no MVC: CONTROLLER. Coordena listar e cadastrar produtos:
 * pede os dados ao DAO, manda a View apresentar e trata as falhas
 * (SQLException e dados inválidos) com mensagens controladas, sem
 * revelar credenciais.
 */
package techstore.controller;

import java.sql.SQLException;

import techstore.dao.ProdutoDao;
import techstore.model.Produto;
import techstore.view.ProdutoView;

public class ProdutoController {

    private ProdutoDao dao;
    private ProdutoView view;

    public ProdutoController(ProdutoDao dao, ProdutoView view) {
        this.dao = dao;
        this.view = view;
    }

    public void listarProdutos() {
        try {
            view.mostrarCatalogo(dao.listarTodos());
        } catch (SQLException erro) {
            view.mostrarMensagem("Falha ao consultar o banco: "
                    + erro.getMessage());
        }
    }

    public void cadastrarProduto(String nome, int estoque) {
        try {
            // A validação de nome/estoque acontece no Model.
            Produto produto = new Produto(nome, estoque);
            int linhas = dao.inserir(produto);
            view.mostrarMensagem("Registros inseridos: " + linhas
                    + " (" + produto.getNome() + ")");
        } catch (IllegalArgumentException erro) {
            view.mostrarMensagem("Dados inválidos: " + erro.getMessage());
        } catch (SQLException erro) {
            view.mostrarMensagem("Falha ao inserir no banco: "
                    + erro.getMessage());
        }
    }
}
