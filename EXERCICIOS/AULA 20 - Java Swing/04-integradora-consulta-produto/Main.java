/*
 * AULA 20 - ATIVIDADE INTEGRADORA 16.2: CONSULTA VISUAL DE PRODUTO
 *
 * Enunciado resumido: View Swing com campo de entrada, botão e área de
 * resultado; o Model fornece os dados e a View apenas os apresenta.
 * Responsabilidades: Produto = Model, ProdutoViewSwing = View,
 * ProdutoController = Controller, Main = monta as peças na EDT.
 *
 * Teste manual: consultar "Mouse", "Teclado", um nome inexistente e
 * o campo vazio (a janela continua aberta para nova tentativa).
 *
 * Como compilar e executar (nesta pasta):
 *   javac Produto.java ProdutoViewSwing.java ProdutoController.java Main.java
 *   java Main
 */
import java.util.ArrayList;
import java.util.List;

import javax.swing.SwingUtilities;

public class Main {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            // Catálogo em memória (Model). Na Aula 21, esses dados
            // passam a vir do banco MySQL via DAO.
            List<Produto> catalogo = new ArrayList<>();
            catalogo.add(new Produto("Mouse", 79.90, 10));
            catalogo.add(new Produto("Teclado", 149.90, 5));
            catalogo.add(new Produto("Monitor", 899.90, 3));

            ProdutoViewSwing view = new ProdutoViewSwing();
            new ProdutoController(catalogo, view);
            view.mostrarJanela();
        });
    }
}
