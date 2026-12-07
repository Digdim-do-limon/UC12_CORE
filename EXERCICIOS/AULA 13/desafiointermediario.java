/*DESAFIO INTERMEDIÁRIO
CADASTRO INTELIGENTE DE PRODUTOS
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
• Preço médio.
Competências Mobilizadas
☑ Scanner
☑ Conversões
☑ ArrayList
☑ Métodos
☑ Operadores
☑ FOR
Evidências Esperadas
☑ Sistema funcional.
☑ Relatório exibido.
☑ Dados corretos. */
public class desafiointermediario {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        ArrayList<String> nomes = new ArrayList<>();
        ArrayList<Double> precos = new ArrayList<>();

        for (int i = 0; i < 5; i++) {
            System.out.print("Digite o nome do produto " + (i + 1) + ": ");
            String nome = ler.nextLine();
            nomes.add(nome);

            System.out.print("Digite o preço do produto " + (i + 1) + ": ");
            double preco = Double.parseDouble(ler.nextLine());
            precos.add(preco);
        }

        double maiorPreco = precos.get(0);
        double menorPreco = precos.get(0);
        double somaPrecos = 0;

        for (double preco : precos) {
            if (preco > maiorPreco) {
                maiorPreco = preco;
            }
            if (preco < menorPreco) {
                menorPreco = preco;
            }
            somaPrecos += preco;
        }

        double precoMedio = somaPrecos / precos.size();

        System.out.println("\nRelatório de Produtos:");
        System.out.println("Total de produtos cadastrados: " + nomes.size());
        System.out.println("Maior preço: R$" + maiorPreco);
        System.out.println("Menor preço: R$" + menorPreco);
        System.out.println("Preço médio: R$" + precoMedio);

        ler.close();
    }
}