/*
 * AULA 20 - DESAFIO AVANÇADO: PAINEL DESKTOP TECHSTORE (opcional)
 *
 * Papel no MVC: MODEL. Valida o estoque na venda: a View coleta a
 * quantidade e o Controller coordena, mas quem decide se a venda pode
 * acontecer é o Produto.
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
