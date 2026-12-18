import java.util.Scanner;
import java.util.TreeSet;

/*
 * AULA 14 - ATIVIDADE INTEGRADORA 03: CATALOGO SEM DUPLICIDADES
 * Objetivo: Implementar TreeSet.
 * Requisitos:
 *   - Cadastrar produtos.
 *   - Eliminar duplicidades.
 *   - Exibir ordenados.
 * Evidencia esperada: lista organizada.
 *
 * O cadastro vai ate o usuario digitar "sair". Se o mesmo produto
 * for digitado duas vezes, o TreeSet guarda uma vez so e ja
 * mantem tudo em ordem alfabetica.
 */
public class Aula14AtividadeCatalogoSemDuplicidades {

    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        TreeSet<String> catalogo = new TreeSet<>();

        // Cadastro de produtos ate digitar "sair"
        while (true) {
            System.out.print("Digite o nome do produto (ou 'sair' para encerrar): ");
            String produto = ler.nextLine();

            if (produto.equalsIgnoreCase("sair")) {
                break;
            }

            // add() devolve false se o produto ja existir no TreeSet
            boolean adicionou = catalogo.add(produto);
            if (!adicionou) {
                System.out.println("Esse produto ja esta no catalogo, nao foi duplicado.");
            }
        }

        // Exibir o catalogo ordenado e sem duplicidades
        System.out.println("\nCatalogo de produtos (ordenado, sem repetidos):");
        for (String produto : catalogo) {
            System.out.println("- " + produto);
        }
        System.out.println("Total de produtos unicos: " + catalogo.size());

        ler.close();
    }
}
