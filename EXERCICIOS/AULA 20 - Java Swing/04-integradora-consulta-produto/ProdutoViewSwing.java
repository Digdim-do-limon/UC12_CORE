/*
 * AULA 20 - ATIVIDADE INTEGRADORA 16.2: CONSULTA VISUAL DE PRODUTO
 *
 * Papel no MVC: VIEW (Swing). Monta a janela com campo de entrada,
 * botão e área de resultado, e expõe métodos para o Controller ler o
 * campo e atualizar os rótulos. Não guarda regra de negócio: quem
 * decide o que mostrar é o Controller, com dados vindos do Model.
 */
import java.awt.BorderLayout;
import java.awt.FlowLayout;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class ProdutoViewSwing {

    private JFrame janela;
    private JTextField campoProduto;
    private JButton botaoConsultar;
    private JLabel rotuloResultado;

    public ProdutoViewSwing() {
        janela = new JFrame("TechStore - Consulta de Produto");
        janela.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel painelPrincipal = new JPanel(new BorderLayout(8, 8));

        JPanel cabecalho = new JPanel(new FlowLayout(FlowLayout.CENTER));
        cabecalho.add(new JLabel("Consulta de Produto"));

        JPanel formulario = new JPanel(new FlowLayout());
        formulario.add(new JLabel("Produto:"));
        campoProduto = new JTextField(15);
        formulario.add(campoProduto);
        botaoConsultar = new JButton("Consultar");
        formulario.add(botaoConsultar);

        rotuloResultado = new JLabel("Digite o nome do produto e clique em Consultar.");
        JPanel rodape = new JPanel(new FlowLayout(FlowLayout.CENTER));
        rodape.add(rotuloResultado);

        painelPrincipal.add(cabecalho, BorderLayout.NORTH);
        painelPrincipal.add(formulario, BorderLayout.CENTER);
        painelPrincipal.add(rodape, BorderLayout.SOUTH);

        janela.setContentPane(painelPrincipal);
        janela.pack();
        janela.setLocationRelativeTo(null);
    }

    public void mostrarJanela() {
        janela.setVisible(true);
    }

    // A View entrega o texto digitado; validar é papel do Controller.
    public String getNomeDigitado() {
        return campoProduto.getText().trim();
    }

    public void mostrarResultado(String texto) {
        rotuloResultado.setText(texto);
        janela.pack(); // reajusta a janela ao tamanho da mensagem
    }

    public JButton getBotaoConsultar() {
        return botaoConsultar;
    }
}
