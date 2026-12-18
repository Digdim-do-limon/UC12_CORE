/*
 * AULA 15 - CLASSES, OBJETOS E ENCAPSULAMENTO
 * Exercicio 03: Criar dois objetos Produto.
 * Exercicio 09: Instanciar tres clientes.
 * Exercicio 10: Exibir informacoes.
 * Desafio Intermediario (Modelando a TechStore): Produto e Cliente
 * com construtores, getters e setters.
 * Desafio Avancado (Mini Dominio da TechStore): Produto, Cliente e
 * Pedido com relacionamentos modelados.
 *
 * A classe Main e onde o programa comeca (metodo main). E aqui que
 * criamos os objetos a partir das classes Produto, Cliente e Pedido.
 * Classe = molde. Objeto = item concreto criado a partir do molde.
 *
 * Produto e Cliente ja estao completos (construtor + getters/setters),
 * entao os objetos sao criados passando os dados direto no construtor
 * e os atributos sao lidos/alterados pelos getters e setters.
 */
public class Main {

    public static void main(String[] args) {

        // ===== Exercicio 03: dois objetos Produto =====
        // Mesmo molde (classe Produto), valores diferentes em cada objeto.
        // Com construtor, os dados ja entram na criacao do objeto.
        Produto produto1 = new Produto("Mouse Gamer", 149.90, 20);
        Produto produto2 = new Produto("Teclado Mecanico", 299.90, 15);

        // ===== Exercicio 09: tres clientes instanciados =====
        // Com construtor, os dados ja entram na criacao do objeto
        Cliente cliente1 = new Cliente("Joao Silva", "joao@email.com", "51 99999-0001", "111.111.111-11");
        Cliente cliente2 = new Cliente("Maria Souza", "maria@email.com", "51 99999-0002", "222.222.222-22");
        Cliente cliente3 = new Cliente("Pedro Santos", "pedro@email.com", "51 99999-0003", "333.333.333-33");

        // ===== Exercicio 10: exibir informacoes =====
        System.out.println("=== PRODUTOS ===");
        System.out.println("Produto: " + produto1.getNome() + " | Preco: R$ " + produto1.getPreco() + " | Estoque: " + produto1.getEstoque());
        System.out.println("Produto: " + produto2.getNome() + " | Preco: R$ " + produto2.getPreco() + " | Estoque: " + produto2.getEstoque());

        System.out.println("\n=== CLIENTES ===");
        cliente1.exibirInformacoes();
        System.out.println("---");
        cliente2.exibirInformacoes();
        System.out.println("---");
        cliente3.exibirInformacoes();

        // Testando getter e setter: alterando o telefone do cliente1
        // pelo setter e lendo de volta pelo getter (encapsulamento)
        cliente1.setTelefone("51 98888-1111");
        System.out.println("\nTelefone atualizado do cliente1: " + cliente1.getTelefone());

        // ===== Desafio Avancado: pedido ligando cliente + produto =====
        // O Pedido guarda os objetos, nao textos soltos: esse e o
        // relacionamento entre as classes do mini dominio TechStore.
        Pedido pedido1 = new Pedido(1001, cliente1, produto1);
        Pedido pedido2 = new Pedido(1002, cliente2, produto2);

        System.out.println("\n=== PEDIDOS ===");
        pedido1.exibirResumo();
        System.out.println("---");
        pedido2.exibirResumo();
    }
}
