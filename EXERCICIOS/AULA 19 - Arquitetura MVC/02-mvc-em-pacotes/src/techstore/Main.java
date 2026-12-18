/*
 * AULA 19 - DESAFIO INTERMEDIÁRIO: MÓDULO MVC TECHSTORE (obrigatório)
 *
 * Enunciado resumido: aplicação textual em pacotes Java (model, view,
 * controller) capaz de consultar estoque, registrar venda válida e
 * recusar venda inválida, com encapsulamento, construtores e validações.
 * Também executa a consulta de cliente dos exercícios 18 a 20.
 *
 * Fluxo: a Main monta Model + View + Controller; o Controller coordena;
 * o Model aplica a regra; a View apresenta o resultado.
 *
 * Como compilar e executar (a partir da pasta 02-mvc-em-pacotes):
 *   javac -d out $(find src -name "*.java")   (Linux/macOS)
 *   java -cp out techstore.Main
 * No Windows (PowerShell), listar os arquivos:
 *   javac -d out (Get-ChildItem -Recurse src -Filter *.java).FullName
 */
package techstore;

import techstore.controller.ClienteController;
import techstore.controller.ProdutoController;
import techstore.model.Cliente;
import techstore.model.Produto;
import techstore.view.ClienteView;
import techstore.view.ProdutoView;

public class Main {

    public static void main(String[] args) {
        // Monta o módulo de produto: Model + View + Controller.
        Produto mouse = new Produto("Mouse", 79.90, 10);
        ProdutoController produtoController =
                new ProdutoController(mouse, new ProdutoView());

        System.out.println("== Consulta de estoque ==");
        produtoController.consultarEstoque();

        System.out.println("\n== Venda válida ==");
        produtoController.registrarVenda(3);   // estoque 10 -> 7

        System.out.println("\n== Venda inválida (acima do estoque) ==");
        produtoController.registrarVenda(20);  // recusada, estoque continua 7

        // Consulta de cliente (exercícios 18 a 20 / integradora 17.2).
        Cliente cliente = new Cliente("Rafael", "rafael@exemplo.com");
        ClienteController clienteController =
                new ClienteController(cliente, new ClienteView());

        System.out.println("\n== Consulta de cliente ==");
        clienteController.consultarCliente();
    }
}
