/*
 * AULA 19 - EXERCÍCIOS PRÁTICOS 13, 14 E 15 (exemplo executável de MVC)
 *
 * Enunciado resumido: executar uma venda válida (13), executar uma venda
 * acima do estoque (14) e comprovar que a View não altera o estoque (15).
 *
 * A Main só monta as peças (Model, View, Controller) e dispara os casos
 * de uso. Resultado esperado: primeira venda aceita, estoque 7; segunda
 * venda recusada, estoque continua 7.
 *
 * Como compilar e executar (nesta pasta):
 *   javac Produto.java ProdutoView.java ProdutoController.java Main.java
 *   java Main
 */
public class Main {

    public static void main(String[] args) {
        Produto produto = new Produto("Mouse", 10);
        ProdutoView view = new ProdutoView();
        ProdutoController controller = new ProdutoController(produto, view);

        // Exercício 13: venda válida (3 de um estoque de 10 -> sobram 7).
        controller.registrarVenda(3);

        // Exercício 14: venda acima do estoque (20 > 7 -> recusada).
        controller.registrarVenda(20);

        // Exercício 15: a View só exibiu mensagens; quem alterou (ou
        // recusou alterar) o estoque foi o Model, via Controller.
    }
}
