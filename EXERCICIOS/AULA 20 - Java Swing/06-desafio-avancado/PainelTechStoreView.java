/*
 * AULA 20 - DESAFIO AVANÇADO: PAINEL DESKTOP TECHSTORE (opcional)
 *
 * Papel no MVC: VIEW (Swing). Coleta nome do produto e quantidade da
 * venda, com botões de consultar e vender, e exibe mensagens de
 * sucesso ou recusa sem fechar a janela. Painéis organizados com
 * BorderLayout, FlowLayout e GridLayout, sem coordenadas absolutas.
 * Nenhuma regra de estoque mora aqui.
 */
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class PainelTechStoreView {

    private JFrame janela;
    private JTextField campoProduto;
    private JTextField campoQuantidade;
    private JButton botaoConsultar;
    private JButton botaoVender;
    private JLabel rotuloResultado;

    public PainelTechStoreView() {
        janela = new JFrame("TechStore - Painel Desktop");
        janela.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel painelPrincipal = new JPanel(new BorderLayout(8, 8));

        JPanel cabecalho = new JPanel(new FlowLayout(FlowLayout.CENTER));
        cabecalho.add(new JLabel("TechStore - Consulta e Venda"));

        // Formulário em grade: produto, quantidade e botões.
        JPanel formulario = new JPanel(new GridLayout(3, 2, 6, 6));
        formulario.add(new JLabel("Produto:"));
        campoProduto = new JTextField(15);
        formulario.add(campoProduto);

        formulario.add(new JLabel("Quantidade da venda:"));
        campoQuantidade = new JTextField(5);
        formulario.add(campoQuantidade);

        botaoConsultar = new JButton("Consultar");
        botaoVender = new JButton("Vender");
        formulario.add(botaoConsultar);
        formulario.add(botaoVender);

        rotuloResultado = new JLabel("Informe um produto para consultar ou vender.");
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

    public String getNomeDigitado() {
        return campoProduto.getText().trim();
    }

    // getText() sempre devolve String: a conversão para número (e o
    // tratamento de erro dela) fica no Controller.
    public String getQuantidadeDigitada() {
        return campoQuantidade.getText().trim();
    }

    public void mostrarResultado(String texto) {
        rotuloResultado.setText(texto);
        janela.pack();
    }

    public JButton getBotaoConsultar() {
        return botaoConsultar;
    }

    public JButton getBotaoVender() {
        return botaoVender;
    }
}
