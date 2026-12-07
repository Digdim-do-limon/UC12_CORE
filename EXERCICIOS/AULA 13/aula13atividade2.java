import java.util.ArrayList;
import java.util.Scanner;

/*ATIVIDADE 02 – ESTOQUE INTELIGENTE
Objetivo
Integrar Scanner, Conversões e Collections.
Tempo Estimado
25 minutos
Contexto Profissional
O estoque precisa registrar quantidades digitadas pelos usuários.
Requisitos
• Receber nome do produto.
• Receber quantidade.
• Converter os valores.
• Armazenar informações.
Evidência Esperada
Dados exibidos corretamente
*/ 
public class aula13atividade2 {
    public static void main(String[] args) {
        Scanner ler = new Scanner (System.in);
        ArrayList <String> produtos = new ArrayList<>();
        ArrayList <Integer> quantidades = new ArrayList<>();

        for (int i = 0; i < 5; i++) {
            System.out.print("Digite o nome do produto " + (i + 1) + ": ");
            String produto = ler.nextLine();
            produtos.add(produto);

            System.out.print("Digite a quantidade do produto " + (i + 1) + ": ");
            int quantidade = Integer.parseInt(ler.nextLine());
            quantidades.add(quantidade);
        }

        System.out.println("\nProdutos cadastrados:");
        for (int i = 0; i < produtos.size(); i++) {
            System.out.println("Produto: " + produtos.get(i) + ", Quantidade: " + quantidades.get(i));
        }

        ler.close();
    }
}
