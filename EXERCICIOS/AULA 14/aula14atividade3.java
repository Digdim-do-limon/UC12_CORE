/*CATÁLOGO COMERCIAL
Objetivo
Integrar todos os conhecimentos da aula.
Tempo Estimado
30 minutos
Contexto Profissional
A TechStore está construindo seu novo catálogo de vendas.
Requisitos
Cadastrar:
• Nome.
• Preço.
• Estoque.
Utilizar:
• Scanner.
• Conversões.
• ArrayList.
*/
import java.util.ArrayList;
import java.util.Scanner;
public class aula14atividade3 {
    public static void main(String[] args) {
        // Implementação do catálogo comercial
        Scanner scanner = new Scanner(System.in);
        ArrayList<String> nomes = new ArrayList<>();
        ArrayList<Double> preços = new ArrayList<>();
        ArrayList<Integer> estoques = new ArrayList<>();

        for (int i = 0; i < 5; i++) {
            System.out.print("Digite o nome do produto " + (i + 1) + ": ");
            String nome = scanner.nextLine();
            nomes.add(nome);

            System.out.print("Digite o preço do produto " + (i + 1) + ": ");
            double preço = Double.parseDouble(scanner.nextLine());
            preços.add(preço);

            System.out.print("Digite a quantidade em estoque do produto " + (i + 1) + ": ");
            int estoque = Integer.parseInt(scanner.nextLine());
            estoques.add(estoque);
        }

        System.out.println("\nProdutos cadastrados:");
        for (int i = 0; i < nomes.size(); i++) {
            System.out.println("Produto: " + nomes.get(i) + ", Preço: R$ " + String.format("%.2f", preços.get(i)) + ", Estoque: " + estoques.get(i));
        }

        scanner.close();
    }
}
