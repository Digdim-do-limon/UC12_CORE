/*
 * AULA 21 - DESAFIO AVANÇADO: CATÁLOGO PERSISTENTE COM DAO (opcional)
 *
 * Enunciado resumido: separar conexão e consulta em um ProdutoDao,
 * reutilizando o MVC da Aula 19; inserir um novo produto com
 * PreparedStatement e consultar os registros após reiniciar a
 * aplicação, validando nome e estoque e tratando falhas.
 *
 * Como testar a persistência:
 *   1) execute sem argumentos: lista o catálogo atual;
 *   2) execute com nome e estoque, ex.: Main Headset 7
 *      (insere o produto e lista de novo);
 *   3) feche e execute sem argumentos outra vez: o produto inserido
 *      continua lá, porque está no MySQL e não só na memória.
 *
 * Pré-requisitos: script banco/techstore_aula21.sql executado, MySQL
 * iniciado e DB_USER/DB_PASSWORD configurados. Execução pela opção
 * Run do VS Code com suporte a Maven e Java.
 */
package techstore;

import techstore.controller.ProdutoController;
import techstore.dao.ProdutoDao;
import techstore.view.ProdutoView;

public class Main {

    public static void main(String[] args) {
        ProdutoController controller =
                new ProdutoController(new ProdutoDao(), new ProdutoView());

        System.out.println("-- Catálogo antes --");
        controller.listarProdutos();

        // Inserção opcional pelos argumentos: nome e estoque.
        if (args.length == 2) {
            try {
                int estoque = Integer.parseInt(args[1]);
                controller.cadastrarProduto(args[0], estoque);
            } catch (NumberFormatException erro) {
                System.out.println("Estoque deve ser um número inteiro.");
                return;
            }

            System.out.println("\n-- Catálogo depois da inserção --");
            controller.listarProdutos();
        } else {
            System.out.println("\nPara inserir: execute com nome e estoque,"
                    + " ex.: Headset 7");
        }
    }
}
