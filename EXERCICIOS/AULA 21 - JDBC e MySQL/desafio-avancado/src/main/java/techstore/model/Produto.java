/*
 * AULA 21 - DESAFIO AVANÇADO: CATÁLOGO PERSISTENTE COM DAO (opcional)
 *
 * Papel no MVC: MODEL. Representa um registro da tabela produtos
 * (id, nome, estoque) e valida nome e estoque antes de qualquer
 * inserção no banco. A restrição CHECK do MySQL é proteção adicional,
 * não substitui esta validação.
 */
package techstore.model;

public class Produto {

    private int id;
    private String nome;
    private int estoque;

    // Produto ainda não salvo: o id é gerado pelo banco (AUTO_INCREMENT).
    public Produto(String nome, int estoque) {
        this(0, nome, estoque);
    }

    // Produto lido do banco, já com id.
    public Produto(int id, String nome, int estoque) {
        if (nome == null || nome.isBlank() || estoque < 0) {
            throw new IllegalArgumentException("Dados inválidos para o produto.");
        }
        this.id = id;
        this.nome = nome;
        this.estoque = estoque;
    }

    public int getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public int getEstoque() {
        return estoque;
    }
}
