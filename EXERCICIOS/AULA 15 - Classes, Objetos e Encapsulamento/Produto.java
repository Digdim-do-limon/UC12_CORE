/*
 * AULA 15 - CLASSES, OBJETOS E ENCAPSULAMENTO
 * Exercicio 01: Criar classe Produto.
 * Exercicio 02: Adicionar tres atributos.
 * Tambem faz parte da Atividade Integradora 01 (Modelagem da Classe
 * Produto) e dos desafios intermediario e avancado.
 *
 * Modelagem da TechStore (material da aula):
 *   Produto: nome, preco e estoque.
 *
 * Encapsulamento: os atributos sao private (protegidos). Quem esta
 * fora da classe so acessa os dados pelos metodos publicos
 * get...() (ler) e set...() (alterar), igual a classe Cliente.
 * O construtor garante que o produto ja "nasca" com os dados
 * preenchidos, como pede o Desafio Intermediario (Produto e Cliente
 * com construtores, getters e setters).
 */
public class Produto {

    // Atributos (caracteristicas do produto) - private = encapsulados
    private String nome;
    private double preco;
    private int estoque;

    // Construtor: metodo especial chamado na criacao do objeto.
    // O "this." diferencia o atributo do parametro com o mesmo nome.
    public Produto(String nome, double preco, int estoque) {
        this.nome = nome;
        this.preco = preco;
        this.estoque = estoque;
    }

    // Getters: permitem LER os atributos encapsulados
    public String getNome() {
        return nome;
    }

    public double getPreco() {
        return preco;
    }

    public int getEstoque() {
        return estoque;
    }

    // Setters: permitem ALTERAR os atributos encapsulados
    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }

    public void setEstoque(int estoque) {
        this.estoque = estoque;
    }

    // Metodos de comportamento: acoes que o produto executa
    // (o material cita vender() e reporEstoque() como exemplos)
    public void vender() {
        estoque--; // vendeu uma unidade, o estoque diminui
    }

    public void reporEstoque(int quantidade) {
        estoque += quantidade; // chegou mercadoria, o estoque aumenta
    }

    // Metodo de comportamento: exibe as informacoes do produto
    public void exibirInformacoes() {
        System.out.println("Nome: " + nome);
        System.out.println("Preco: R$ " + preco);
        System.out.println("Estoque: " + estoque);
    }
}
