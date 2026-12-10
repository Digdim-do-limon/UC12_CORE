/*CATÁLOGO COMERCIAL TECHSTORE
Contexto Profissional
A TechStore deseja classificar automaticamente seus produtos.
Objetivo
Desenvolver um mini sistema comercial.
Requisitos Obrigatórios
Cadastrar:
• Nome.
• Preço.
• Estoque.
Classificar:
Plain Text
Preço até 100 = PROMOÇÃO
Preço entre 101 e 500 = NORMAL
Acima de 500 = PREMIUM
Gerar relatório contendo:
• Quantidade cadastrada.
• Preço médio.
• Produtos premium.
• Produtos em promoção */
import java.util.ArrayList;
import java.util.Scanner;

public class aula14desafioavancado {
    public static void main(String[] args) {
        // Implementação do mini sistema comercial
        Scanner scanner = new Scanner(System.in);
        ArrayList<String> nomes = new ArrayList<>();
        ArrayList<Double> preços = new ArrayList<>();
        ArrayList<Integer> estoques = new ArrayList<>();

        while (true) {
            System.out.print("Digite o nome do produto (ou 'sair' para encerrar): ");
            String nome = scanner.nextLine();
            if (nome.equalsIgnoreCase("sair")) {
                break;
            }
            nomes.add(nome);

            System.out.print("Digite o preço do produto: ");
            double preço = Double.parseDouble(scanner.nextLine());
            preços.add(preço);

            System.out.print("Digite a quantidade em estoque do produto: ");
            int estoque = Integer.parseInt(scanner.nextLine());
            estoques.add(estoque);
        }

        if (nomes.size() > 0) {
            double somaPreços = 0;
            int produtosPremium = 0;
            int produtosPromocao = 0;

            for (double preço : preços) {
                somaPreços += preço;
                if (preço > 500) {
                    produtosPremium++;
                } else if (preço <= 100) {
                    produtosPromocao++;
                }
            }

            double preçoMédio = somaPreços / preços.size();

            System.out.println("\nResumo dos produtos cadastrados:");
            System.out.println("Quantidade cadastrada: " + nomes.size());
            System.out.println("Preço médio: R$ " + String.format("%.2f", preçoMédio));
            System.out.println("Produtos premium: " + produtosPremium);
            System.out.println("Produtos em promoção: " + produtosPromocao);
        } else {
            System.out.println("Nenhum produto cadastrado.");
        }

        scanner.close();
        
    }
    
}
