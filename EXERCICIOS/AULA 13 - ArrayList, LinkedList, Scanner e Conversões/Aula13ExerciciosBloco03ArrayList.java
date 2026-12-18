import java.util.ArrayList;

/*
 * AULA 13 - EXERCICIOS PRATICOS - BLOCO 03: ARRAYLIST
 * Exercicio 11: Criar ArrayList de produtos.
 * Exercicio 12: Adicionar tres produtos.
 * Exercicio 13: Exibir todos os produtos.
 * Exercicio 14: Exibir quantidade cadastrada.
 * Exercicio 15: Remover um produto.
 *
 * Ideia do bloco: diferente do array (tamanho fixo), o ArrayList cresce
 * e diminui conforme adicionamos e removemos itens.
 */
public class Aula13ExerciciosBloco03ArrayList {

    public static void main(String[] args) {
        // Exercicio 11 - criar o ArrayList (nao precisa definir tamanho)
        ArrayList<String> produtos = new ArrayList<>();

        // Exercicio 12 - adicionar tres produtos com add()
        produtos.add("Mouse");
        produtos.add("Teclado");
        produtos.add("Monitor");

        // Exercicio 13 - exibir todos (for especial / for-each)
        System.out.println("Produtos cadastrados:");
        for (String produto : produtos) {
            System.out.println("- " + produto);
        }

        // Exercicio 14 - quantidade cadastrada com size()
        System.out.println("Quantidade cadastrada: " + produtos.size());

        // Exercicio 15 - remover um produto
        // remove(1) remove pela posicao (indice 1 = "Teclado").
        // Tambem existe remove("Teclado"), que remove pelo valor.
        produtos.remove(1);

        System.out.println("\nDepois da remocao:");
        for (String produto : produtos) {
            System.out.println("- " + produto);
        }
        System.out.println("Quantidade restante: " + produtos.size());

        // Extra do conteudo da aula: get(indice) le um item especifico
        // e isEmpty() diz se a lista esta vazia.
        System.out.println("Primeiro produto: " + produtos.get(0));
        System.out.println("A lista esta vazia? " + produtos.isEmpty());
    }
}
