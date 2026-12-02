/*ATIVIDADE 01 – ORGANIZAÇÃO DE NOVO SETOR DE 
ARMAZENAMENTO
Objetivo
Praticar a utilização da estrutura FOR.
Tempo Estimado
15 minutos
Contexto Profissional
A TechStore está ampliando seu centro de distribuição.
Um novo corredor foi construído para armazenar periféricos de informática, como teclados, 
mouses e webcams.
Antes do início das operações, todas as posições de armazenamento precisam ser identificadas e 
cadastradas no sistema logístico.
O gerente do depósito determinou que o corredor possuirá 15 posições numeradas 
sequencialmente.
Para evitar erros de cadastro manual, foi solicitado o desenvolvimento de uma rotina automática 
para gerar essa identificação.
Requisitos
O sistema deverá exibir:
PRATELEIRA 01
PRATELEIRA 02
PRATELEIRA 03
...
PRATELEIRA 15
Passo a Passo
1. Criar uma estrutura FOR.
2. Controlar a numeração utilizando um contador.
3. Exibir todas as posições.
4. Garantir que a contagem comece em 1.
5. Garantir que a última posição seja a 15.
Evidência Esperada
Listagem completa das posições disponíveis para armazenamento.
Critério de Sucesso
Todas as posições são exibidas corretamente e em ordem crescent */



public class aula10atividade1 {
    public static void main(String[] args) {

        for(int i = 1; i <= 15; i++) {

            System.out.println( " PRATELEIRA " + i);

        


    }
    
}
}
