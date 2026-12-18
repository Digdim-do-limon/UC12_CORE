/*
 * AULA 16 - Herança e polimorfismo
 * Exercícios práticos 9 a 12: criar a classe-base ItemCatalogo.
 *
 * Enunciado resumido: na TechStore, produtos físicos e serviços são itens
 * comercializados e compartilham descrição e preço. Essa parte comum fica
 * na superclasse ItemCatalogo; cada especialização (subclasse) acrescenta
 * apenas o que é só dela.
 *
 * Relação de herança: "ProdutoFisico É UM TIPO DE ItemCatalogo" e
 * "Servico É UM TIPO DE ItemCatalogo". Já "Pedido TEM itens" seria
 * composição, não herança.
 */
public class ItemCatalogo {

    // Atributos privados (encapsulamento, Aula 15): quem usa a classe não
    // altera descrição/preço diretamente, só lê pelos getters.
    private String descricao;
    private double preco;

    // Construtor: inicializa os dois atributos já na criação do objeto.
    // Construtores NÃO são herdados: cada subclasse terá o seu e chamará
    // este com super(...).
    public ItemCatalogo(String descricao, double preco) {
        // Validação simples com if (desafio avançado pede regras de entrada):
        // descrição vazia e preço negativo são corrigidos com aviso, para o
        // objeto nunca nascer em um estado inválido.
        if (descricao == null || descricao.isEmpty()) {
            System.out.println("Aviso: descricao vazia, usando 'Sem descricao'.");
            this.descricao = "Sem descricao";
        } else {
            this.descricao = descricao;
        }

        if (preco < 0) {
            System.out.println("Aviso: preco negativo para '" + this.descricao
                    + "', corrigido para R$ 0.00.");
            this.preco = 0;
        } else {
            this.preco = preco;
        }
    }

    // Getters: leitura controlada dos atributos privados.
    public String getDescricao() {
        return descricao;
    }

    public double getPreco() {
        return preco;
    }

    // Método comum a todos os itens do catálogo. As subclasses vão
    // SOBRESCREVER este método (@Override) para acrescentar suas
    // informações específicas, reaproveitando esta parte com super.
    public String apresentar() {
        return descricao + " - R$ " + String.format("%.2f", preco);
    }
}
