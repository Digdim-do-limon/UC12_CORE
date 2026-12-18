/*
 * AULA 19 - EXERCÍCIO PRÁTICO 12 (exemplo executável de MVC em terminal)
 *
 * Enunciado resumido: criar o Controller com referências ao Model e à View.
 *
 * Papel no MVC: CONTROLLER. Coordena o caso de uso "registrar venda":
 * pede ao Model para executar a regra e manda a View mostrar o resultado.
 * Ele não contém a regra do estoque (isso é do Produto) nem imprime
 * direto no terminal (isso é da View).
 */
public class ProdutoController {

    private Produto produto;    // referência ao Model
    private ProdutoView view;   // referência à View

    public ProdutoController(Produto produto, ProdutoView view) {
        this.produto = produto;
        this.view = view;
    }

    public void registrarVenda(int quantidade) {
        // 1) O Model decide se a venda pode acontecer.
        boolean realizada = produto.vender(quantidade);

        // 2) A View apenas apresenta o resultado da decisão.
        view.mostrar(realizada ? "Venda realizada." : "Venda recusada.");
        view.mostrar("Estoque atual de " + produto.getNome() + ": " + produto.getEstoque());
    }
}
