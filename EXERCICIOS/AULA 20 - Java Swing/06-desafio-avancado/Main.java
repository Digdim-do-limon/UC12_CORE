/*
 * AULA 20 - DESAFIO AVANÇADO: PAINEL DESKTOP TECHSTORE (opcional)
 *
 * Enunciado resumido: ampliar a interface para consulta e solicitação
 * de venda. A View coleta a quantidade, o Controller coordena e o
 * Model valida o estoque, com mensagens de sucesso ou recusa sem
 * fechar a janela. Sem JDBC/banco de dados (Aula 21).
 *
 * Testes manuais sugeridos: consultar "Mouse"; vender 2 (sucesso);
 * vender 20 (recusa por estoque); vender com quantidade vazia ou
 * "abc" (mensagem de quantidade inválida); produto inexistente.
 *
 * Como compilar e executar (nesta pasta):
 *   javac Produto.java PainelTechStoreView.java VendaController.java Main.java
 *   java Main
 */
import java.util.ArrayList;
import java.util.List;

import javax.swing.SwingUtilities;

public class Main {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            List<Produto> catalogo = new ArrayList<>();
            catalogo.add(new Produto("Mouse", 79.90, 10));
            catalogo.add(new Produto("Teclado", 149.90, 5));
            catalogo.add(new Produto("Monitor", 899.90, 3));

            PainelTechStoreView view = new PainelTechStoreView();
            new VendaController(catalogo, view);
            view.mostrarJanela();
        });
    }
}
