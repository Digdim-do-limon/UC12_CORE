/*
 * AULA 19 - DESAFIO AVANÇADO: DAO EM MEMÓRIA
 *
 * Implementação do ProdutoDao usando ArrayList (Collections). Serve
 * para esta etapa do curso, antes do JDBC/MySQL da Aula 21. Não é
 * persistência de verdade: ao encerrar o programa, os dados somem.
 */
package techstore.dao;

import java.util.ArrayList;
import java.util.List;

import techstore.model.Produto;

public class ProdutoDaoMemoria implements ProdutoDao {

    private List<Produto> produtos = new ArrayList<>();

    @Override
    public void salvar(Produto produto) {
        produtos.add(produto);
    }

    @Override
    public List<Produto> listarTodos() {
        // Devolve uma cópia para ninguém alterar a lista interna do DAO.
        return new ArrayList<>(produtos);
    }

    @Override
    public Produto buscarPorNome(String nome) {
        for (Produto produto : produtos) {
            if (produto.getNome().equalsIgnoreCase(nome)) {
                return produto;
            }
        }
        return null;
    }
}
