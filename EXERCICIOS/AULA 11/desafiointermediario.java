/*. DESAFIO INTERMEDIÁRIO
ANÁLISE DE ESTOQUE PARA CAMPANHA PROMOCIONAL
Contexto Profissional
A TechStore está preparando uma campanha nacional de vendas.
Antes de incluir um produto na campanha, a gerência exige que ele possua estoque suficiente 
para atender a demanda prevista.
Produtos com menos de 10 unidades não poderão participar.
Produtos
Mouse
Teclado
Monitor
Headset
Webcam
Notebook
Estoques
15
8
12
4
20
7
Objetivo
Identificar quais produtos estão aptos para participar da campanha.
Requisitos Obrigatórios
O sistema deverá:
• Criar arrays para produtos e estoques.
• Percorrer os arrays.
• Verificar os estoques
• Exibir apenas produtos com estoque igual ou superior a 10 unidades.
• Informar o total de produtos aprovados.
Conhecimentos Integrados
☑ Variáveis
☑ Operadores
☑ IF
☑ FOR
☑ Arrays
☑ Contadores
Evidências Esperadas
☑ Produtos aprovados exibidos.
☑ Quantidade de aprovados calculada.
☑ Programa executado sem erros. */
public class desafiointermediario {
    public static void main(String[] args) {
        // Arrays com os produtos e seus respectivos estoques
        String[] produtos = {"Mouse", "Teclado", "Monitor", "Headset", "Webcam", "Notebook"};
        int[] estoques = {15, 8, 12, 4, 20, 7};

        System.out.println("Produtos aptos para a campanha promocional (estoque >= 10):");
        
        // Contador para produtos aprovados
        int totalAprovados = 0;

        // Percorrer os arrays de produtos e estoques
        for (int i = 0; i < produtos.length; i++) {
            // Verificar se o estoque é suficiente
            if (estoques[i] >= 10) {
                // Exibir o produto aprovado
                System.out.println("Produto: " + produtos[i] + " - Estoque: " + estoques[i]);
                totalAprovados++;
            }
        }

        // Exibir o total de produtos aprovados
        System.out.println("Total de produtos aprovados: " + totalAprovados);
    }
}