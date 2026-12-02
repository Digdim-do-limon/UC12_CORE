/*9. DESAFIO DA AULA
DESAFIO INTEGRADOR – PROCESSAMENTO DE 
RECEBIMENTO DE NOTEBOOKS
Contexto Profissional
A TechStore recebeu um grande carregamento contendo 50 notebooks destinados à expansão 
do estoque.
O setor de logística possui um procedimento obrigatório antes do armazenamento:
1. Identificar cada equipamento.
2. Organizar os equipamentos em lotes.
3. Registrar a quantidade processada.
4. Confirmar a conclusão da operação.
Atualmente esse processo é realizado manualmente, gerando atrasos e falhas operacionais.
Seu papel será desenvolver uma solução automatizada para apoiar essa operação.
Objetivo
Desenvolver uma aplicação capaz de processar automaticamente o lote recebido.
Requisitos Obrigatórios
O sistema deverá:
• Gerar 50 etiquetas.
• Utilizar numeração sequencial.
• Exibir cada identificação no formato:
NOTEBOOK-001
NOTEBOOK-002
NOTEBOOK-003
...
NOTEBOOK-050
Além disso:
• A cada 10 equipamentos exibir:
LOTE 1 FINALIZADO
seguindo a mesma lógica para os demais lotes.
Ao final:
TOTAL PROCESSADO: 50 EQUIPAMENTOS
PROCESSAMENTO CONCLUÍDO COM SUCESSO
Conhecimentos Integrados
Esta atividade exige a utilização de:
☑ Variáveis
☑ Contadores
☑ Operadores Matemáticos
☑ Operadores Relacionais
☑ Estruturas Condicionais
☑ Estruturas de Repetição
☑ Formatação de Saída*/
public class desafioaula10 {
    public static void main(String[] args) {
        
for (int i = 1; i <= 50; i++) {
   
    System.out.println( "NOTEBOOK-00" + i);
   

 
  
        if (i% 10 == 0) {
        System.out.println("LOTE " + (i/10) +  " FINALIZADO" );

        
    }
   

   

        
    }

    
}
}





    

    


