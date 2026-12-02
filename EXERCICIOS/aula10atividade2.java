/*ATIVIDADE 02 – IDENTIFICAÇÃO DE LOTES DE RECEBIMENTO
Objetivo
Integrar estruturas de repetição, condicionais e operadores matemáticos.
Tempo Estimado
20 minutos
Contexto Profissional
Um caminhão recém-chegado entregou 25 monitores destinados ao estoque da TechStore.
Antes do armazenamento, cada equipamento deve receber uma etiqueta individual para controle 
patrimonial.
Além disso, a conferência dos produtos ocorre em grupos de cinco unidades.
Sempre que um grupo é concluído, o operador precisa ser informado para iniciar uma nova 
conferência física.
A intenção é automatizar esse controle através de um programa Java.
Requisitos
O sistema deverá:
• Gerar etiquetas para os 25 monitores.
• Numerar cada equipamento.
• Informar quando um lote for concluído.
Exemplo:
MONITOR-001
MONITOR-002
MONITOR-003
MONITOR-004
MONITOR-005
LOTE CONCLUÍDO
Conhecimentos Utilizados
☑ Variáveis
☑ FOR
☑ IF
☑ Operador %
☑ Concatenação de textos
Passo a Passo
1. Criar um laço para percorrer os 25 equipamentos.
2. Exibir uma etiqueta para cada monitor.
3. Identificar grupos de cinco unidades.
4. Informar o encerramento do lote.
Evidência Esperada
Geração completa das etiquetas e identificação correta dos lotes.
Critério de Sucesso
As mensagens de lote concluído aparecem após os itens 5, 10, 15, 20 e 25. */

public class aula10atividade2 {
    public static void main(String[] args) {

        for(int i = 1; i <= 25; i++) {

            System.out.println( "MONITOR-00" + i);

            if(i % 5 == 0) {
                System.out.println("LOTE CONCLUÍDO");
            }
            system.out.println("");
        }
    }
}