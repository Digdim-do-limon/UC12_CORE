/*
 * AULA 20 - DESAFIO INTERMEDIÁRIO: PRIMEIRA INTERFACE TECHSTORE
 *
 * Papel no MVC: VIEW (Swing). Janela com JFrame, JPanel, JLabel e
 * Layout Managers (BorderLayout no painel principal, FlowLayout nos
 * painéis internos e GridLayout na área de resultado), campo de texto
 * e botão de consulta. Exibe nome e estoque em rótulos próprios.
 * Sem coordenadas absolutas: redimensionar a janela reorganiza os
 * componentes pelos layouts.
 */
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class ConsultaProdutoView {

    private JFrame janela;
    private JTextField campoProduto;
    private JButton botaoConsultar;
    private JLabel rotuloNome;
    private JLabel rotuloEstoque;
    private JLabel rotuloMensagem;

    public ConsultaProdutoView() {
        janela = new JFrame("TechStore");
        janela.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel painelPrincipal = new JPanel(new BorderLayout(8, 8));

        // Cabeçalho com o título da aplicação.
        JPanel cabecalho = new JPanel(new FlowLayout(FlowLayout.CENTER));
        cabecalho.add(new JLabel("TechStore - Consulta de Produto"));

        // Formulário: rótulo, campo e botão em sequência.
        JPanel formulario = new JPanel(new FlowLayout());
        formulario.add(new JLabel("Produto:"));
        campoProduto = new JTextField(15);
        formulario.add(campoProduto);
        botaoConsultar = new JButton("Consultar");
        formulario.add(botaoConsultar);

        // Resultado: grade de 2 linhas (nome e estoque) + mensagem.
        JPanel resultado = new JPanel(new GridLayout(3, 1, 4, 4));
        rotuloNome = new JLabel("Nome: -");
        rotuloEstoque = new JLabel("Estoque: -");
        rotuloMensagem = new JLabel("Digite o nome do produto e clique em Consultar.");
        resultado.add(rotuloNome);
        resultado.add(rotuloEstoque);
        resultado.add(rotuloMensagem);

        painelPrincipal.add(cabecalho, BorderLayout.NORTH);
        painelPrincipal.add(formulario, BorderLayout.CENTER);
        painelPrincipal.add(resultado, BorderLayout.SOUTH);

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

    // Mostra os dados vindos do Model, já decididos pelo Controller.
    public void mostrarProduto(Produto produto) {
        rotuloNome.setText("Nome: " + produto.getNome());
        rotuloEstoque.setText("Estoque: " + produto.getEstoque() + " unidade(s)");
        rotuloMensagem.setText("Consulta realizada com sucesso.");
        janela.pack();
    }

    public void mostrarMensagem(String mensagem) {
        rotuloNome.setText("Nome: -");
        rotuloEstoque.setText("Estoque: -");
        rotuloMensagem.setText(mensagem);
        janela.pack();
    }

    public JButton getBotaoConsultar() {
        return botaoConsultar;
    }
}
