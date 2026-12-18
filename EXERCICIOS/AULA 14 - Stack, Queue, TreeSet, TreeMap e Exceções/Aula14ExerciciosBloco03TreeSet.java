import java.util.TreeSet;

/*
 * AULA 14 - EXERCICIOS PRATICOS - BLOCO 03: TREESET
 * Exercicio 11: Cadastrar produtos repetidos.
 * Exercicio 12: Exibir resultado.
 * Exercicio 13: Verificar ordenacao.
 * Exercicio 14: Adicionar novos produtos.
 * Exercicio 15: Exibir quantidade.
 *
 * Ideia do bloco: o TreeSet guarda os itens ORDENADOS automaticamente
 * e NAO aceita repetidos. Serve para catalogos sem duplicidades,
 * lista de categorias, cidades, fabricantes etc.
 */
public class Aula14ExerciciosBloco03TreeSet {

    public static void main(String[] args) {
        TreeSet<String> produtos = new TreeSet<>();

        // Exercicio 11 - cadastrar produtos, inclusive repetidos
        produtos.add("Mouse");
        produtos.add("Teclado");
        produtos.add("Mouse");   // repetido: sera ignorado
        produtos.add("Monitor");
        produtos.add("Teclado"); // repetido: sera ignorado

        // Exercicio 12 - exibir o resultado
        System.out.println("Produtos: " + produtos);

        // Exercicio 13 - verificar a ordenacao
        // Repare: mesmo cadastrando fora de ordem, a exibicao sai em
        // ordem alfabetica (Monitor, Mouse, Teclado) e sem repetidos.
        System.out.println("Repare que saiu ordenado e sem duplicidades.");

        // Exercicio 14 - adicionar novos produtos
        produtos.add("Headset");
        produtos.add("Webcam");

        // Exercicio 15 - exibir a quantidade (so conta os unicos)
        System.out.println("Produtos atualizados: " + produtos);
        System.out.println("Quantidade de produtos unicos: " + produtos.size());
    }
}
