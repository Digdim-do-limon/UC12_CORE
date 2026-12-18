/*
 * AULA 19 - DESAFIO AVANÇADO: ARQUITETURA MODULAR TECHSTORE (opcional)
 *
 * Enunciado resumido: ampliar o módulo para consulta de catálogo e
 * registro de vendas em memória, com Model, View e Controller, DAO em
 * memória justificado, Collections, tratamento de exceções e pelo menos
 * três cenários de teste (na Main). Sem Swing (conteúdo da Aula 20).
 *
 * Papel no MVC: MODEL. Igual ao do desafio intermediário; a diferença
 * do avançado está no catálogo (vários produtos) e no DAO.
 */
package techstore.model;

public class Produto {

    private String nome;
    private double preco;
    private int estoque;

    public Produto(String nome, double preco, int estoque) {
        if (nome == null || nome.isBlank() || preco < 0 || estoque < 0) {
            throw new IllegalArgumentException("Dados inválidos para o produto.");
        }
        this.nome = nome;
        this.preco = preco;
        this.estoque = estoque;
    }

    public String getNome() {
        return nome;
    }

    public double getPreco() {
        return preco;
    }

    public int getEstoque() {
        return estoque;
    }

    public boolean vender(int quantidade) {
        if (quantidade <= 0 || quantidade > estoque) {
            return false;
        }
        estoque -= quantidade;
        return true;
    }
}
