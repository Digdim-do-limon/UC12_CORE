/*
 * AULA 20 - ATIVIDADE INTEGRADORA 16.2: CONSULTA VISUAL DE PRODUTO
 *
 * Papel no MVC: CONTROLLER. Liga o clique do botão à consulta: lê o
 * nome da View, valida a entrada vazia, busca o produto no catálogo
 * (lista em memória de objetos do Model) e manda a View apresentar.
 * O ActionListener fica pequeno, como orienta o PDF: ele só chama
 * consultar(), sem regra de estoque dentro do evento.
 */
import java.util.List;

public class ProdutoController {

    private List<Produto> catalogo;
    private ProdutoViewSwing view;

    public ProdutoController(List<Produto> catalogo, ProdutoViewSwing view) {
        this.catalogo = catalogo;
        this.view = view;

        // Vínculo inicial entre ação visual e operação do programa.
        view.getBotaoConsultar().addActionListener(e -> consultar());
    }

    public void consultar() {
        String nome = view.getNomeDigitado();

        if (nome.isEmpty()) {
            view.mostrarResultado("Informe o nome do produto para consultar.");
            return;
        }

        for (Produto produto : catalogo) {
            if (produto.getNome().equalsIgnoreCase(nome)) {
                view.mostrarResultado(String.format(
                        "%s | Preço: R$ %.2f | Estoque: %d unidade(s)",
                        produto.getNome(), produto.getPreco(), produto.getEstoque()));
                return;
            }
        }

        view.mostrarResultado("Produto não encontrado: " + nome);
    }
}
