/*
 * AULA 20 - EXEMPLO EXECUTÁVEL: PRIMEIRA JANELA SWING
 *
 * Enunciado resumido: janela com rótulo (JLabel), campo de texto
 * (JTextField), botão (JButton) e mensagem de resultado, organizados
 * com Layout Managers (BorderLayout + FlowLayout), sem coordenadas
 * absolutas. Campo vazio pede uma entrada válida sem fechar a janela.
 *
 * Conceitos: a janela é criada dentro de SwingUtilities.invokeLater,
 * que agenda a criação na Event Dispatch Thread (EDT), a thread que
 * cuida dos eventos e do desenho da interface.
 *
 * Como compilar e executar (nesta pasta):
 *   javac PrimeiraJanela.java
 *   java PrimeiraJanela
 */
import java.awt.BorderLayout;
import java.awt.FlowLayout;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;

public class PrimeiraJanela {

    public static void main(String[] args) {
        // Cria e mostra a interface na EDT.
        SwingUtilities.invokeLater(() -> {
            JFrame janela = new JFrame("Primeira Janela");
            janela.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

            // Painel principal: BorderLayout divide em regiões
            // (CENTER, EAST, SOUTH etc.).
            JPanel painel = new JPanel(new BorderLayout(8, 8));

            // Painel do formulário: FlowLayout coloca os componentes
            // em sequência, um ao lado do outro.
            JPanel formulario = new JPanel(new FlowLayout());
            JLabel rotulo = new JLabel("Nome:");
            JTextField campo = new JTextField(15);
            JButton botao = new JButton("Mostrar");
            JLabel resultado = new JLabel("Informe seu nome.");

            formulario.add(rotulo);
            formulario.add(campo);
            painel.add(formulario, BorderLayout.CENTER);
            painel.add(botao, BorderLayout.EAST);
            painel.add(resultado, BorderLayout.SOUTH);

            // Evento do botão: código pequeno, só lê o campo,
            // valida o vazio e atualiza o rótulo de resultado.
            botao.addActionListener(e -> {
                String nome = campo.getText().trim();
                resultado.setText(nome.isEmpty()
                        ? "Informe um nome válido."
                        : "Olá, " + nome + "!");
            });

            janela.setContentPane(painel);
            janela.pack(); // dimensiona conforme os componentes
            janela.setLocationRelativeTo(null); // centraliza na tela
            janela.setVisible(true);
        });
    }
}
