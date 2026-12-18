/*
 * AULA 20 - ATIVIDADE INTEGRADORA 16.2: CONSULTA VISUAL DE PRODUTO
 *
 * Papel no MVC: MODEL. Fornece os dados do produto e protege a regra
 * do estoque (mesmo Model da Aula 19). Não conhece Swing: nenhuma
 * classe gráfica é importada aqui, por isso a troca da View textual
 * pela janela não exigiu mudar o domínio.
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
