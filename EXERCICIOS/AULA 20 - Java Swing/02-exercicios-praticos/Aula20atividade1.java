/*
 * AULA 20 - EXERCÍCIOS PRÁTICOS 9 A 23 (sequência de construção)
 *
 * Os exercícios 9 a 23 são passos de uma mesma janela TechStore, por
 * isso estão reunidos neste arquivo, com o número de cada passo nos
 * comentários:
 *   9  janela JFrame com título TechStore
 *   10 operação de fechamento da janela
 *   11 JPanel adicionado ao JFrame
 *   12 JLabel com o título da aplicação
 *   13 FlowLayout em um painel
 *   14 BorderLayout na janela
 *   15 painel de cabeçalho e painel central
 *   16 rótulos para produto e estoque
 *   17 campo de texto para o nome do produto
 *   18 botão de consulta
 *   19 atualizar um JLabel após clicar no botão
 *   20 tratar entrada textual vazia
 *   21 redimensionar a janela e observar o layout (manual, ao executar)
 *   22 componentes sem coordenadas absolutas (só Layout Managers)
 *   23 documentar a interface (README da aula) e evidências no GitHub
 *
 * Como compilar e executar (nesta pasta):
 *   javac Aula20atividade1.java
 *   java Aula20atividade1
 */
import java.awt.BorderLayout;
import java.awt.FlowLayout;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;

public class Aula20atividade1 {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            // Exercício 9: janela com título TechStore.
            JFrame janela = new JFrame("TechStore");

            // Exercício 10: fechar a janela encerra a aplicação.
            janela.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

            // Exercícios 11 e 14: painel principal com BorderLayout.
            JPanel painelPrincipal = new JPanel(new BorderLayout(8, 8));

            // Exercícios 12 e 15: cabeçalho com o título da aplicação.
            JPanel cabecalho = new JPanel(new FlowLayout(FlowLayout.CENTER));
            cabecalho.add(new JLabel("TechStore - Consulta de Produto"));

            // Exercícios 13, 15, 16, 17 e 18: painel central com
            // FlowLayout, rótulos, campo de texto e botão de consulta.
            JPanel painelCentral = new JPanel(new FlowLayout());
            JLabel rotuloProduto = new JLabel("Produto:");
            JTextField campoProduto = new JTextField(15);
            JButton botaoConsultar = new JButton("Consultar");
            JLabel rotuloEstoque = new JLabel("Estoque: -");

            painelCentral.add(rotuloProduto);
            painelCentral.add(campoProduto);
            painelCentral.add(botaoConsultar);
            painelCentral.add(rotuloEstoque);

            // Rótulo de mensagens (resultado/avisos) no rodapé.
            JLabel mensagem = new JLabel("Digite o nome de um produto e clique em Consultar.");

            painelPrincipal.add(cabecalho, BorderLayout.NORTH);
            painelPrincipal.add(painelCentral, BorderLayout.CENTER);
            painelPrincipal.add(mensagem, BorderLayout.SOUTH);

            // Exercícios 19 e 20: ao clicar, atualiza o JLabel;
            // entrada vazia é tratada sem fechar a janela.
            botaoConsultar.addActionListener(e -> {
                String nome = campoProduto.getText().trim();
                if (nome.isEmpty()) {
                    mensagem.setText("Informe o nome do produto para consultar.");
                    rotuloEstoque.setText("Estoque: -");
                } else {
                    // Nesta sequência de exercícios ainda não há Model:
                    // a consulta de verdade, com Model e Controller,
                    // está na integradora 16.2 e nos desafios.
                    mensagem.setText("Produto informado: " + nome);
                }
            });

            janela.setContentPane(painelPrincipal);
            janela.pack();
            janela.setLocationRelativeTo(null);
            janela.setVisible(true);
            // Exercício 21: ao executar, arraste a borda da janela e
            // observe os componentes se reorganizando pelo layout.
        });
    }
}
