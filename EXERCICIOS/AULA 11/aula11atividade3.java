/*ATIVIDADE 03 – ANÁLISE DE PEDIDOS PARA FRETE 
GRATUITO
Objetivo
Integrar todos os conhecimentos estudados até a Aula 11.
Tempo Estimado
25 minutos
Contexto Profissional
A TechStore lançou uma campanha onde pedidos acima de R$ 1.000 recebem frete gratuito.
Os valores dos pedidos já estão armazenados em um array.
A equipe comercial precisa identificar rapidamente quais clientes terão direito ao benefício.
Dados
450
1200
850
2000
650
1500
Requisitos
O sistema deverá:
• Percorrer o vetor.
• Localizar pedidos elegíveis.
• Exibir apenas pedidos acima de R$ 1.000.
• Exibir o valor encontrado.
Conhecimentos Utilizados
☑ Arrays
☑ FOR
☑ IF
☑ Operadores Relacionais
☑ Variáveis
Evidência Esperada
Lista com todos os pedidos elegíveis. */
public class aula11atividade3 {
    public static void main(String[] args) {
        // Array com os valores dos pedidos
        double[] pedidos = {450, 1200, 850, 2000, 650, 1500};

        System.out.println("Pedidos elegíveis para frete gratuito (acima de R$ 1.000):");
        
        // Percorrer o vetor de pedidos
        for (int i = 0; i < pedidos.length; i++) {
            // Verificar se o pedido é elegível
            if (pedidos[i] > 1000) {
                // Exibir o valor do pedido elegível
                System.out.println("Pedido: R$ " + pedidos[i]);
            }
        }
    }
}