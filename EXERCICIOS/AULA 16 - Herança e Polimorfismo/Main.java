/*
 * AULA 16 - Herança e polimorfismo
 * Exercícios práticos 17 a 19 e 22 e 23 + atividades integradoras 13.1 e 13.2.
 *
 * Enunciado resumido: instanciar dois produtos físicos, guardar um objeto
 * de subclasse em uma referência do tipo-base, chamar apresentar() por essa
 * referência e, por fim, montar um ArrayList<ItemCatalogo> misto (produtos
 * e serviços) e apresentar todos sem testar o tipo de cada um.
 *
 * Justificativa da hierarquia (atividade 13.1): ProdutoFisico e Servico são
 * tipos de ItemCatalogo porque compartilham descrição, preço e a operação
 * apresentar(). O que muda é só o detalhe de cada um (estoque x duração),
 * e é isso que cada sobrescrita acrescenta.
 */
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        // Exercício 17: dois produtos físicos com valores diferentes.
        ProdutoFisico mouse = new ProdutoFisico("Mouse gamer", 149.90, 12);
        ProdutoFisico teclado = new ProdutoFisico("Teclado mecanico", 299.90, 5);

        System.out.println("== Produtos fisicos ==");
        System.out.println(mouse.apresentar());
        System.out.println(teclado.apresentar());

        // Exercícios 18 e 19: referência do tipo-base apontando para objeto
        // da subclasse. A variável é ItemCatalogo, mas quem executa o
        // apresentar() é o ProdutoFisico: o Java olha o tipo REAL do objeto.
        // Isso é o polimorfismo.
        ItemCatalogo item = new ProdutoFisico("Monitor 24 polegadas", 899.90, 3);
        System.out.println("\n== Referencia ItemCatalogo -> objeto ProdutoFisico ==");
        System.out.println(item.apresentar());

        // Exercícios 22 e 23 + integradora 13.2: catálogo misto em uma
        // lista de referências da superclasse. O laço chama o MESMO método
        // em todos e cada objeto responde do seu jeito, sem nenhum if
        // verificando tipo. Se amanhã entrar um tipo novo de item, este
        // laço continua igual: é por isso que ele é mais extensível do que
        // uma sequência de ifs por tipo.
        ArrayList<ItemCatalogo> catalogo = new ArrayList<>();
        catalogo.add(mouse);
        catalogo.add(teclado);
        catalogo.add(item);
        catalogo.add(new Servico("Instalacao de rede", 250.00, 2));
        catalogo.add(new Servico("Formatacao com backup", 180.00, 3));

        System.out.println("\n== Catalogo completo (relatorio polimorfico) ==");
        for (ItemCatalogo itemCatalogo : catalogo) {
            System.out.println(itemCatalogo.apresentar());
        }
    }
}
