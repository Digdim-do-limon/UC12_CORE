/*
 * AULA 15 - CLASSES, OBJETOS E ENCAPSULAMENTO
 * Atividade Integradora 03: Modelagem da Classe Pedido.
 * Desafio Avancado (Mini Dominio da TechStore): criar Produto,
 * Cliente e Pedido, modelar os relacionamentos e documentar
 * as decisoes.
 *
 * Modelagem da TechStore (material da aula):
 *   Pedido: numero, cliente, produto e valor.
 *
 * DECISOES DE MODELAGEM:
 * - O Pedido nao guarda o nome do cliente nem o nome do produto
 *   como texto solto: ele guarda os OBJETOS Cliente e Produto.
 *   Isso e o relacionamento entre classes: um pedido "tem um"
 *   cliente e "tem um" produto.
 * - O valor do pedido e o preco do produto no momento da compra,
 *   por isso ele e calculado no construtor a partir de produto.preco.
 * - Atributos private com getters/setters (encapsulamento),
 *   igual a classe Cliente.
 *
 * OBS.: a classe Produto (exercicios 01 e 02) ainda esta em
 * andamento e por enquanto tem os atributos nome/preco/estoque
 * acessiveis diretamente, sem construtor e sem getters. Por isso
 * aqui lemos produto.nome e produto.preco direto. Quando o Produto
 * ganhar construtor e getters (como o Cliente), e so trocar para
 * produto.getNome() e produto.getPreco().
 */
public class Pedido {

    // Atributos do pedido - repare que cliente e produto sao objetos
    private int numero;
    private Cliente cliente;
    private Produto produto;
    private double valor;

    // Construtor: o pedido ja nasce ligado a um cliente e a um produto
    public Pedido(int numero, Cliente cliente, Produto produto) {
        this.numero = numero;
        this.cliente = cliente;
        this.produto = produto;
        this.valor = produto.preco; // valor = preco do produto comprado
    }

    // Getters
    public int getNumero() {
        return numero;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public Produto getProduto() {
        return produto;
    }

    public double getValor() {
        return valor;
    }

    // Setters
    public void setNumero(int numero) {
        this.numero = numero;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public void setProduto(Produto produto) {
        this.produto = produto;
        this.valor = produto.preco; // se trocar o produto, o valor acompanha
    }

    public void setValor(double valor) {
        this.valor = valor;
    }

    // Metodo de comportamento: mostra o resumo do pedido usando os
    // dados dos objetos relacionados (cliente e produto)
    public void exibirResumo() {
        System.out.println("Pedido numero: " + numero);
        System.out.println("Cliente: " + cliente.getNome());
        System.out.println("Produto: " + produto.nome);
        System.out.println("Valor: R$ " + valor);
    }
}
