/*
 * AULA 20 - ATIVIDADE INTEGRADORA 16.1: PRIMEIRA TELA TECHSTORE
 *
 * Enunciado resumido: janela de apresentação com título, área central
 * e mensagem de orientação, usando JFrame com painéis organizados por
 * BorderLayout e FlowLayout e JLabel para identificar as regiões.
 * Validar abertura, fechamento e redimensionamento ao executar.
 *
 * Como compilar e executar (nesta pasta):
 *   javac Aula20integradora1.java
 *   java Aula20integradora1
 */
import java.awt.BorderLayout;
import java.awt.FlowLayout;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;

public class Aula20integradora1 {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame janela = new JFrame("TechStore");
            janela.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

            // Painel principal dividido em regiões pelo BorderLayout.
            JPanel painelPrincipal = new JPanel(new BorderLayout(8, 8));

            // Cabeçalho (NORTH): título da aplicação.
            JPanel cabecalho = new JPanel(new FlowLayout(FlowLayout.CENTER));
            cabecalho.add(new JLabel("TechStore"));

            // Área central (CENTER): apresentação da tela.
            JPanel areaCentral = new JPanel(new FlowLayout(FlowLayout.CENTER));
            areaCentral.add(new JLabel("Bem-vindo à TechStore!"));
            areaCentral.add(new JLabel("Aqui serão consultados produtos e estoques."));

            // Rodapé (SOUTH): mensagem de orientação ao usuário.
            JPanel rodape = new JPanel(new FlowLayout(FlowLayout.CENTER));
            rodape.add(new JLabel("Use a tela de consulta para buscar um produto."));

            painelPrincipal.add(cabecalho, BorderLayout.NORTH);
            painelPrincipal.add(areaCentral, BorderLayout.CENTER);
            painelPrincipal.add(rodape, BorderLayout.SOUTH);

            janela.setContentPane(painelPrincipal);
            janela.pack();
            janela.setLocationRelativeTo(null);
            janela.setVisible(true);
            // Validação manual: abrir, redimensionar (os painéis se
            // ajustam pelo layout) e fechar (a aplicação encerra).
        });
    }
}
