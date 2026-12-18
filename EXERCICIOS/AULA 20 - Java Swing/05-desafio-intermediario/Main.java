/*
 * AULA 20 - DESAFIO INTERMEDIÁRIO: PRIMEIRA INTERFACE TECHSTORE
 * (obrigatório)
 *
 * Enunciado resumido: aplicação Swing com JFrame, JPanel, JLabel e
 * Layout Managers, campo e botão para consultar o produto, exibindo
 * nome e estoque, tratando entrada vazia, permitindo
 * redimensionamento e mantendo as regras fora da View.
 * Entrega: código, README e captura da aplicação em funcionamento
 * (tirar o print ao executar e anexar no repositório).
 *
 * Como compilar e executar (nesta pasta):
 *   javac Produto.java ConsultaProdutoView.java ConsultaProdutoController.java Main.java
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

            ConsultaProdutoView view = new ConsultaProdutoView();
            new ConsultaProdutoController(catalogo, view);
            view.mostrarJanela();
        });
    }
}
