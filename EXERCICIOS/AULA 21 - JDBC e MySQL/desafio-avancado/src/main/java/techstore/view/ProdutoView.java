/*
 * AULA 21 - DESAFIO AVANÇADO: CATÁLOGO PERSISTENTE COM DAO
 *
 * Papel no MVC: VIEW textual. Apresenta o catálogo e as mensagens.
 * Não abre conexão nem conhece SQL: recebe os produtos prontos do
 * Controller. (Reutilizar a View Swing da Aula 20 é opcional.)
 */
package techstore.view;

import java.util.List;

import techstore.model.Produto;

public class ProdutoView {

    public void mostrarMensagem(String mensagem) {
        System.out.println(mensagem);
    }

    public void mostrarCatalogo(List<Produto> produtos) {
        System.out.println("== Catálogo persistente TechStore ==");
        if (produtos.isEmpty()) {
            System.out.println("Nenhum produto cadastrado.");
            return;
        }
        for (Produto produto : produtos) {
            System.out.println(produto.getId() + " | " + produto.getNome()
                    + " | estoque: " + produto.getEstoque());
        }
    }
}
