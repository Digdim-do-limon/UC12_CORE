

import java.util.ArrayList;
import java.util.Scanner;

/*. DESAFIO AVANÇADO
CATÁLOGO COMERCIAL TECHSTORE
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
• Produtos em promoção.
Competências Mobilizadas
☑ ArrayList
☑ LinkedList
☑ Scanner
☑ Conversões
☑ Métodos
☑ Operadores
☑ Estruturas Condicionais
☑ Estruturas de Repetição
Evidências Esperadas
☑ Sistema funcional.
☑ Relatório correto.
☑ Regras implementadas.
☑ Programa executado sem erros */
public class desafioavancado {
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

        double somaPrecos = 0;
        int produtosPromocao = 0;
        int produtosPremium = 0;

        for (double preco : precos) {
            somaPrecos += preco;
            if (preco <= 100) {
                produtosPromocao++;
            } else if (preco > 500) {
                produtosPremium++;
            }
        }

        double precoMedio = somaPrecos / precos.size();

        System.out.println("\nRelatório de Produtos:");
        System.out.println("Total de produtos cadastrados: " + nomes.size());
        System.out.println("Preço médio: R$" + precoMedio);
        System.out.println("Produtos em promoção: " + produtosPromocao);
        System.out.println("Produtos premium: " + produtosPremium);

        ler.close();
    }
}


