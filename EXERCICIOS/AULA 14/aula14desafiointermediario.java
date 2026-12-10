/*CADASTRO INTELIGENTE DE PRODUTOS
Contexto Profissional
A equipe comercial precisa analisar rapidamente os produtos cadastrados.
Objetivo
Desenvolver um sistema de cadastro dinâmico.
Requisitos Obrigatórios
Cadastrar:
• Nome.
• Preço.
Ao final exibir:
• Total de produtos.
• Maior preço.
• Menor preço.
• Preço médio. */

import java.util.ArrayList;
import java.util.Scanner;


public class aula14desafiointermediario {
    public static void main(String[] args) {
        // Implementação do cadastro inteligente de produtos
        Scanner scanner = new Scanner(System.in);
        ArrayList<String> nomes = new ArrayList<>();
        ArrayList<Double> preços = new ArrayList<>();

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
        }

        if (nomes.size() > 0) {
            double maiorPreço = preços.get(0);
            double menorPreço = preços.get(0);
            double somaPreços = 0;

            for (double preço : preços) {
                if (preço > maiorPreço) {
                    maiorPreço = preço;
                }
                if (preço < menorPreço) {
                    menorPreço = preço;
                }
                somaPreços += preço;
            }

            double preçoMédio = somaPreços / preços.size();

            System.out.println("\nResumo dos produtos cadastrados:");
            System.out.println("Total de produtos: " + nomes.size());
            System.out.println("Maior preço: R$ " + String.format("%.2f", maiorPreço));
            System.out.println("Menor preço: R$ " + String.format("%.2f", menorPreço));
            System.out.println("Preço médio: R$ " + String.format("%.2f", preçoMédio));
        } else {
            System.out.println("Nenhum produto foi cadastrado.");
        }

        scanner.close();
    }
    
}
