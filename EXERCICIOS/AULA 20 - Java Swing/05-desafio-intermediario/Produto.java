/*
 * AULA 20 - DESAFIO INTERMEDIÁRIO: PRIMEIRA INTERFACE TECHSTORE
 * (obrigatório)
 *
 * Papel no MVC: MODEL (o mesmo da Aula 19). Fornece nome, preço e
 * estoque e protege a regra de venda. A interface Swing apenas
 * apresenta esses dados; nenhuma regra de negócio fica na View.
 */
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
