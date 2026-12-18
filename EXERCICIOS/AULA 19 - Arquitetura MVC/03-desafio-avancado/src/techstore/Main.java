/*
 * AULA 19 - DESAFIO AVANÇADO: ARQUITETURA MODULAR TECHSTORE (opcional)
 *
 * Executa três cenários de teste pedidos no desafio:
 *   1) consulta do catálogo;
 *   2) venda válida;
 *   3) venda inválida (acima do estoque) + produto inexistente.
 *
 * Como compilar e executar (a partir da pasta 03-desafio-avancado):
 *   javac -d out $(find src -name "*.java")   (Linux/macOS)
 *   java -cp out techstore.Main
 */
package techstore;

import techstore.controller.CatalogoController;
import techstore.dao.ProdutoDao;
import techstore.dao.ProdutoDaoMemoria;
import techstore.model.Produto;
import techstore.view.CatalogoView;

public class Main {

    public static void main(String[] args) {
        // Catálogo em memória, guardado pelo DAO.
        ProdutoDao dao = new ProdutoDaoMemoria();
        dao.salvar(new Produto("Mouse", 79.90, 10));
        dao.salvar(new Produto("Teclado", 149.90, 5));
        dao.salvar(new Produto("Monitor", 899.90, 3));

        CatalogoController controller =
                new CatalogoController(dao, new CatalogoView());

        // Cenário de teste 1: consultar o catálogo completo.
        System.out.println("-- Teste 1: consulta de catálogo --");
        controller.consultarCatalogo();

        // Cenário de teste 2: venda válida (Mouse 10 -> 8).
        System.out.println("\n-- Teste 2: venda válida --");
        controller.registrarVenda("Mouse", 2);

        // Cenário de teste 3: vendas inválidas, sem alterar o estoque.
        System.out.println("\n-- Teste 3: vendas inválidas --");
        controller.registrarVenda("Monitor", 10); // acima do estoque (3)
        controller.registrarVenda("Impressora", 1); // produto inexistente

        System.out.println("\n-- Catálogo após os testes --");
        controller.consultarCatalogo();
    }
}
