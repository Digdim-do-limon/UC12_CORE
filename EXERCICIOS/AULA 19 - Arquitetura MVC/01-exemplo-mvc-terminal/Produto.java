/*
 * AULA 19 - EXERCÍCIOS PRÁTICOS 9 E 10 (exemplo executável de MVC em terminal)
 *
 * Enunciado resumido: criar a classe Produto com atributos encapsulados
 * (exercício 9) e implementar a regra vender() no Model (exercício 10).
 *
 * Papel no MVC: MODEL. Guarda os dados do produto e protege a regra de
 * negócio "o estoque nunca fica negativo". Não lê teclado nem imprime
 * mensagens: quem apresenta é a View e quem coordena é o Controller.
 */
public class Produto {

    // Atributos privados = encapsulamento: ninguém de fora altera o
    // estoque diretamente; a única forma de mexer nele é vender().
    private String nome;
    private int estoque;

    // Construtor valida os dados logo na criação do objeto.
    public Produto(String nome, int estoque) {
        if (nome == null || nome.isBlank() || estoque < 0) {
            throw new IllegalArgumentException("Dados inválidos para o produto.");
        }
        this.nome = nome;
        this.estoque = estoque;
    }

    public String getNome() {
        return nome;
    }

    public int getEstoque() {
        return estoque;
    }

    /*
     * Regra de negócio da venda, dentro do Model:
     * - quantidade menor ou igual a zero é inválida;
     * - quantidade maior que o estoque é recusada;
     * - nos dois casos o estoque NÃO muda e o retorno é false.
     * Retornar boolean permite ao Controller avisar a View do resultado
     * sem o Model precisar imprimir nada.
     */
    public boolean vender(int quantidade) {
        if (quantidade <= 0 || quantidade > estoque) {
            return false;
        }
        estoque -= quantidade;
        return true;
    }
}
