import java.util.ArrayList;
import java.util.Scanner;

/*ATIVIDADE 03 – CATÁLOGO COMERCIAL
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
• Métodos.
Evidência Esperada
Relatório exibido corretamente */

public class aula3atividade3 {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        ArrayList<String> nomes = new ArrayList<>();
        ArrayList<Double> precos = new ArrayList<>();
        ArrayList<Integer> estoques = new ArrayList<>();

        for (int i = 0; i < 5; i++) {
            System.out.print("Digite o nome do produto " + (i + 1) + ": ");
            String nome = ler.nextLine();
            nomes.add(nome);

            System.out.print("Digite o preço do produto " + (i + 1) + ": ");
            double preco = Double.parseDouble(ler.nextLine());
            precos.add(preco);

            System.out.print("Digite a quantidade em estoque do produto " + (i + 1) + ": ");
            int estoque = Integer.parseInt(ler.nextLine());
            estoques.add(estoque);
        }

        System.out.println("\nCatálogo de Produtos:");
        for (int i = 0; i < nomes.size(); i++) {
            System.out.println("Produto: " + nomes.get(i) + ", Preço: R$" + precos.get(i) + ", Estoque: " + estoques.get(i));
        }

        ler.close();
    }
}