/*
 * AULA 19 - EXERCÍCIOS PRÁTICOS 16 E 17 + DESAFIO INTERMEDIÁRIO
 *
 * Enunciado resumido: criar os pacotes model, view e controller (16),
 * mover as classes para os pacotes ajustando package/import (17) e montar
 * o módulo MVC da TechStore capaz de consultar estoque, registrar venda
 * válida e recusar venda inválida (desafio intermediário).
 *
 * Papel no MVC: MODEL (pacote techstore.model). Mesma regra do exemplo
 * em terminal, agora com preço, porque o módulo consulta o produto
 * completo. A declaração package abaixo precisa corresponder à pasta
 * onde o arquivo está: src/techstore/model.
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

    // Regra de negócio: estoque nunca fica negativo (ver exemplo 01).
    public boolean vender(int quantidade) {
        if (quantidade <= 0 || quantidade > estoque) {
            return false;
        }
        estoque -= quantidade;
        return true;
    }
}
