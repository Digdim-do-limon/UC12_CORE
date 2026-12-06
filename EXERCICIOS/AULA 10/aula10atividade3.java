/*ATIVIDADE 03 – ANÁLISE DE PEDIDOS APROVADOS PARA 
EXPEDIÇÃO
Objetivo
Integrar os conhecimentos das aulas anteriores.
Tempo Estimado
25 minutos
Contexto Profissional
Ao final do dia, a TechStore possui uma fila de pedidos aguardando separação para envio.
O setor financeiro informou que apenas os pedidos com numeração par foram aprovados para 
expedição.
Os demais continuam aguardando validação de pagamento.
Foi solicitado o desenvolvimento de uma rotina capaz de identificar automaticamente os pedidos 
liberados.
Requisitos
O sistema deverá:
• Analisar os pedidos de 1 a 20.
• Identificar os pedidos pares.
• Exibir apenas os pedidos aprovados.
Exemplo:
PEDIDO 2 APROVADO PARA EXPEDIÇÃO
PEDIDO 4 APROVADO PARA EXPEDIÇÃO
PEDIDO 6 APROVADO PARA EXPEDIÇÃO
Conhecimentos Utilizados
☑ FOR
☑ IF
☑ Operador %
☑ Operadores Relacionais
☑ Estruturas Condicionais
Passo a Passo
1. Percorrer todos os pedidos.
2. Identificar pedidos pares.
3. Exibir apenas os aprovados.
4. Ignorar os não aprovados.
Evidência Esperada
Relação contendo exclusivamente os pedidos autorizados.
Critério de Sucesso
Somente pedidos pares aparecem no resultado do programa */


public class aula10atividade3{


public static void main(String[]args){
    for (int i = 1; i <= 20; i++) {

        if(i % 2==0){ 
        
        
    System.out.println("PEDIDO "+ i +" APROVADO PARA EXPEDIÇÃO ");
            
        }
        
    }









}




}