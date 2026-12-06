/*ATIVIDADE 02 – ANÁLISE DE PRODUTOS EM PROMOÇÃO
Objetivo
Integrar métodos, arrays, FOR e condicionais.
Tempo Estimado
20 minutos
Contexto Profissional
A TechStore iniciou uma campanha promocional e deseja listar apenas produtos com estoque 
suficiente para venda.
Os produtos e estoques estão armazenados em arrays.
O processamento deverá ocorrer dentro de um método específico.
Requisitos
Criar um método:
analisarProdutos()
O método deverá:
• Receber arrays de produtos e estoque.
• Percorrer os arrays.
• Exibir apenas itens com estoque maior que zero.
Conhecimentos Utilizados
☑ Métodos
☑ Parâmetros
☑ Arrays
☑ FOR
☑ IF
Evidência Esperada
Lista correta dos produtos disponíveis. */
public class aula12atividade2 {
    public static void main(String[] args) {
        // Arrays de produtos e estoques
        String[] produtos = {"Notebook", "Mouse", "Teclado", "Monitor", "Impressora"};
        int[] estoques = {5, 0, 3, 2, 0};

        // Chamando o método para analisar produtos
        analisarProdutos(produtos, estoques);
    }

    // Método para analisar produtos e exibir apenas os disponíveis
    public static void analisarProdutos(String[] produtos, int[] estoques) {
        System.out.println("Produtos disponíveis em promoção:");
        for (int i = 0; i < produtos.length; i++) {
            if (estoques[i] > 0) {
                System.out.println(produtos[i] + " - Estoque: " + estoques[i]);
            }
        }
    }
}