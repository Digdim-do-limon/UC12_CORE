/*
 * AULA 18 - Clean Code: organização, legibilidade e refatoração
 * Exercício prático 18: revisar getters e setters desnecessários.
 *
 * Enunciado resumido: nem toda classe precisa de getter e setter para tudo.
 * Um setEstoque() livre permitiria deixar o estoque negativo de qualquer
 * lugar do sistema. Em vez disso, esta classe expõe só o que faz sentido:
 * - leitura pelos getters necessários;
 * - mudança de estoque só pela operação de negócio baixarEstoque(), que
 *   valida antes de alterar.
 * Assim o encapsulamento protege a regra, em vez de ser só formalidade.
 */
public class ProdutoRefatorado {

    // Mesma constante de negócio do EstoqueDepois, agora junto dos dados
    // do produto, que é quem conhece a própria situação de estoque.
    private static final int ESTOQUE_MINIMO = 5;

    private String nome;
    private double preco;
    private int quantidadeEmEstoque;

    public ProdutoRefatorado(String nome, double preco, int quantidadeEmEstoque) {
        this.nome = nome;
        this.preco = preco;
        this.quantidadeEmEstoque = quantidadeEmEstoque;
    }

    public String getNome() {
        return nome;
    }

    public double getPreco() {
        return preco;
    }

    public int getQuantidadeEmEstoque() {
        return quantidadeEmEstoque;
    }

    // Sem setQuantidadeEmEstoque(): o estoque só muda por uma venda válida.
    // Retorna true se a baixa aconteceu, false se a venda foi negada.
    public boolean baixarEstoque(int quantidadeVendida) {
        if (quantidadeVendida <= 0) {
            return false;
        }
        if (quantidadeVendida > quantidadeEmEstoque) {
            return false;
        }
        quantidadeEmEstoque -= quantidadeVendida;
        return true;
    }

    public boolean estaSemEstoque() {
        return quantidadeEmEstoque == 0;
    }

    public boolean estaEmEstoqueCritico() {
        return quantidadeEmEstoque > 0 && quantidadeEmEstoque <= ESTOQUE_MINIMO;
    }

    // Valor parado em estoque: regra do produto, calculada num lugar só.
    public double valorEmEstoque() {
        return preco * quantidadeEmEstoque;
    }

    public String apresentar() {
        return nome + " - R$ " + String.format("%.2f", preco)
                + " | estoque: " + quantidadeEmEstoque + " un.";
    }
}
