/*ATIVIDADE 02 – IDENTIFICAÇÃO DE PRODUTOS DISPONÍVEIS
Objetivo
Integrar Arrays, FOR e IF.
Tempo Estimado
20 minutos
Contexto Profissional
A equipe comercial deseja preparar uma campanha promocional.
Antes da divulgação é necessário identificar quais produtos realmente possuem unidades 
disponíveis para venda.
O setor de estoque forneceu as seguintes quantidades:
15
0
8
0
20
Requisitos

O sistema deverá:
• Analisar todas as posições do vetor.
• Identificar produtos com estoque maior que zero.
• Exibir apenas os produtos disponíveis.
Conhecimentos Utilizados
☑ Arrays
☑ FOR
☑ IF
☑ Operadores Relacionais
Evidência Esperada
Somente produtos disponíveis aparecem no resultado.*/
public class aula11atividade2 {
    public static void main(String[] args) {
        String[] produtos = new String[5];
        produtos[0] = "Mouse Gamer";
        produtos[1] = "Teclado Mecânico";
        produtos[2] = "Headset RGB";
        produtos[3] = "Webcam Full HD";
        produtos[4] = "Monitor Gamer";

        int[] estoque = new int[5];
        estoque[0] = 15;
        estoque[1] = 0;
        estoque[2] = 8;
        estoque[3] = 0;
        estoque[4] = 20;

        System.out.println("Produtos disponíveis para venda:");
        for (int i = 0; i < produtos.length; i++) {
            if (estoque[i] > 0) {
                System.out.println((i + 1) + ". " + produtos[i]);
            }
        }
    }
}