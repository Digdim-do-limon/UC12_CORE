import java.util.LinkedList;

/*
 * AULA 13 - EXERCICIOS PRATICOS - BLOCO 04: LINKEDLIST
 * Exercicio 16: Criar LinkedList de cidades.
 * Exercicio 17: Adicionar cinco cidades.
 * Exercicio 18: Exibir a lista.
 * Exercicio 19: Remover uma cidade.
 * Exercicio 20: Exibir quantidade restante.
 *
 * Ideia do bloco: a LinkedList tambem e dinamica, mas por dentro usa
 * nos encadeados (cada elemento conhece o proximo), enquanto o
 * ArrayList usa um array interno que cresce sozinho. Na pratica do
 * dia a dia, o ArrayList e o mais usado; a LinkedList aparece em
 * casos especificos, como filas (tema da aula 14).
 */
public class Aula13ExerciciosBloco04LinkedList {

    public static void main(String[] args) {
        // Exercicio 16 - criar a LinkedList de cidades
        LinkedList<String> cidades = new LinkedList<>();

        // Exercicio 17 - adicionar cinco cidades com add()
        cidades.add("Porto Alegre");
        cidades.add("Canoas");
        cidades.add("Gravatai");
        cidades.add("Viamao");
        cidades.add("Novo Hamburgo");

        // Exercicio 18 - exibir a lista
        System.out.println("Cidades cadastradas:");
        for (String cidade : cidades) {
            System.out.println("- " + cidade);
        }

        // Exercicio 19 - remover uma cidade (pelo valor)
        cidades.remove("Viamao");

        // Exercicio 20 - quantidade restante com size()
        System.out.println("\nDepois da remocao:");
        for (String cidade : cidades) {
            System.out.println("- " + cidade);
        }
        System.out.println("Quantidade restante: " + cidades.size());

        // Extras do conteudo da aula: primeiro e ultimo elemento
        System.out.println("Primeira cidade: " + cidades.getFirst());
        System.out.println("Ultima cidade: " + cidades.getLast());
    }
}
