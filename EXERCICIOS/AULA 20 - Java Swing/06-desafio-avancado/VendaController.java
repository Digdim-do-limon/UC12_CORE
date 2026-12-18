/*
 * AULA 20 - DESAFIO AVANÇADO: PAINEL DESKTOP TECHSTORE (opcional)
 *
 * Papel no MVC: CONTROLLER. Coordena consultar e vender:
 * - lê os campos da View;
 * - converte a quantidade de String para int tratando
 *   NumberFormatException (texto vazio ou não numérico);
 * - pede ao Model para validar e executar a venda;
 * - manda a View mostrar sucesso ou recusa, sem fechar a janela.
 */
import java.util.List;

public class VendaController {

    private List<Produto> catalogo;
    private PainelTechStoreView view;

    public VendaController(List<Produto> catalogo, PainelTechStoreView view) {
        this.catalogo = catalogo;
        this.view = view;

        // Eventos pequenos: cada botão só chama o caso de uso.
        view.getBotaoConsultar().addActionListener(e -> consultar());
        view.getBotaoVender().addActionListener(e -> vender());
    }

    public void consultar() {
        Produto produto = buscarProdutoDigitado();
        if (produto != null) {
            view.mostrarResultado(String.format(
                    "%s | Preço: R$ %.2f | Estoque: %d unidade(s)",
                    produto.getNome(), produto.getPreco(), produto.getEstoque()));
        }
    }

    public void vender() {
        Produto produto = buscarProdutoDigitado();
        if (produto == null) {
            return;
        }

        int quantidade;
        try {
            // Conversão do texto do campo para número.
            quantidade = Integer.parseInt(view.getQuantidadeDigitada());
        } catch (NumberFormatException erro) {
            view.mostrarResultado("Informe uma quantidade válida (número inteiro).");
            return;
        }

        // O Model decide: quantidade <= 0 ou acima do estoque é recusada.
        boolean realizada = produto.vender(quantidade);
        view.mostrarResultado(realizada
                ? "Venda realizada: " + quantidade + "x " + produto.getNome()
                        + " (estoque restante: " + produto.getEstoque() + ")"
                : "Venda recusada para " + produto.getNome()
                        + ": quantidade inválida ou acima do estoque ("
                        + produto.getEstoque() + ").");
    }

    // Busca compartilhada pelos dois casos de uso, já avisando a View
    // quando o nome está vazio ou o produto não existe.
    private Produto buscarProdutoDigitado() {
        String nome = view.getNomeDigitado();
        if (nome.isEmpty()) {
            view.mostrarResultado("Informe o nome do produto.");
            return null;
        }

        for (Produto produto : catalogo) {
            if (produto.getNome().equalsIgnoreCase(nome)) {
                return produto;
            }
        }

        view.mostrarResultado("Produto não encontrado: " + nome);
        return null;
    }
}
