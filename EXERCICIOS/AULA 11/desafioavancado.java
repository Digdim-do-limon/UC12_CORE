/*DESAFIO AVANÇADO
PAINEL DE CLASSIFICAÇÃO DE ESTOQUE DA TECHSTORE
Contexto Profissional
Após analisar os produtos elegíveis para a campanha promocional, a direção da TechStore 
solicitou uma visão mais detalhada do estoque.
O objetivo agora não é apenas identificar produtos aprovados.
O sistema deverá classificar automaticamente a situação de cada produto para auxiliar as 
decisões de compra e reposição.
Produtos
Mouse
Teclado
Monitor
Headset
Webcam
Notebook

Estoques

Objetivo
Criar um painel que classifique cada produto de acordo com sEstoques
15
0
12
4
20
7
Objetivo
Criar um painel que classifique cada produto de acordo com sua situação de estoque.
Regras
Se o estoque for:
0
Exibir:
SEM ESTOQUE
Se o estoque estiver entre:
1 e 4
Exibir:
REPOSIÇÃO URGENTE
Se o estoque estiver entre:
5 e 9
Exibir:
ESTOQUE CRÍTICO
Se o estoque estiver entre:
10 e 20
Exibir:
ESTOQUE NORMAL
Exemplo Esperado
PRODUTO: MOUSE
ESTOQUE: 15
STATUS: ESTOQUE NORMAL
PRODUTO: TECLADO
ESTOQUE: 0
STATUS: SEM ESTOQUE
PRODUTO: HEADSET
ESTOQUE: 4
STATUS: REPOSIÇÃO URGENTE
Requisitos Adicionais
Ao final exibir:
TOTAL ANALISADOS
TOTAL SEM ESTOQUE
TOTAL REPOSIÇÃO URGENTE
TOTAL ESTOQUE CRÍTICO
TOTAL ESTOQUE NORMA */
public class desafioavancado {
    public static void main(String[] args) {
        // Arrays com os produtos e seus respectivos estoques
        String[] produtos = {"Mouse", "Teclado", "Monitor", "Headset", "Webcam", "Notebook"};
        int[] estoques = {15, 0, 12, 4, 20, 7};

        // Contadores para cada categoria de estoque
        int totalSemEstoque = 0;
        int totalReposicaoUrgente = 0;
        int totalEstoqueCritico = 0;
        int totalEstoqueNormal = 0;

        System.out.println("Painel de Classificação de Estoque da TechStore:");

        // Percorrer os arrays de produtos e estoques
        for (int i = 0; i < produtos.length; i++) {
            String status;

            // Classificar o status do estoque
            if (estoques[i] == 0) {
                status = "SEM ESTOQUE";
                totalSemEstoque++;
            } else if (estoques[i] >= 1 && estoques[i] <= 4) {
                status = "REPOSIÇÃO URGENTE";
                totalReposicaoUrgente++;
            } else if (estoques[i] >= 5 && estoques[i] <= 9) {
                status = "ESTOQUE CRÍTICO";
                totalEstoqueCritico++;
            } else { // Estoque entre 10 e 20
                status = "ESTOQUE NORMAL";
                totalEstoqueNormal++;
            }

            // Exibir o produto e seu status
            System.out.println("PRODUTO: " + produtos[i]);
            System.out.println("ESTOQUE: " + estoques[i]);
            System.out.println("STATUS: " + status);
            System.out.println();
        }

        // Exibir os totais ao final
        System.out.println("TOTAL ANALISADOS: " + produtos.length);
        System.out.println("TOTAL SEM ESTOQUE: " + totalSemEstoque);
        System.out.println("TOTAL REPOSIÇÃO URGENTE: " + totalReposicaoUrgente);
        System.out.println("TOTAL ESTOQUE CRÍTICO: " + totalEstoqueCritico);
        System.out.println("TOTAL ESTOQUE NORMAL: " + totalEstoqueNormal);
    }
}