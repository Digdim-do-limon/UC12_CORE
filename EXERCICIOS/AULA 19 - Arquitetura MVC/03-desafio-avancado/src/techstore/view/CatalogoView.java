/*
 * AULA 19 - DESAFIO AVANÇADO
 *
 * Papel no MVC: VIEW textual. Apresenta o catálogo e as mensagens.
 * Como ela só recebe dados prontos e exibe, uma futura janela Swing
 * (Aula 20) pode ocupar este lugar reaproveitando Model, DAO e
 * Controller sem alterar as regras do domínio.
 */
package techstore.view;

import java.util.List;

import techstore.model.Produto;

public class CatalogoView {

    public void mostrarMensagem(String mensagem) {
        System.out.println(mensagem);
    }

    public void mostrarCatalogo(List<Produto> produtos) {
        System.out.println("== Catálogo TechStore ==");
        for (Produto produto : produtos) {
            System.out.printf("%s | R$ %.2f | estoque: %d%n",
                    produto.getNome(), produto.getPreco(), produto.getEstoque());
        }
    }
}
