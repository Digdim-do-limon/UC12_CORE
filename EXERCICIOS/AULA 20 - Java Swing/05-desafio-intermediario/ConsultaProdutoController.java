/*
 * AULA 20 - DESAFIO INTERMEDIÁRIO: PRIMEIRA INTERFACE TECHSTORE
 *
 * Papel no MVC: CONTROLLER. Ao clicar em Consultar, lê o nome da
 * View, trata a entrada vazia, busca o produto no catálogo e manda a
 * View exibir nome e estoque. A janela nunca fecha por causa de uma
 * entrada inválida: o usuário pode tentar de novo.
 */
import java.util.List;

public class ConsultaProdutoController {

    private List<Produto> catalogo;
    private ConsultaProdutoView view;

    public ConsultaProdutoController(List<Produto> catalogo,
                                     ConsultaProdutoView view) {
        this.catalogo = catalogo;
        this.view = view;
        view.getBotaoConsultar().addActionListener(e -> consultar());
    }

    public void consultar() {
        String nome = view.getNomeDigitado();

        if (nome.isEmpty()) {
            view.mostrarMensagem("Informe o nome do produto para consultar.");
            return;
        }

        for (Produto produto : catalogo) {
            if (produto.getNome().equalsIgnoreCase(nome)) {
                view.mostrarProduto(produto);
                return;
            }
        }

        view.mostrarMensagem("Produto não encontrado: " + nome);
    }
}
