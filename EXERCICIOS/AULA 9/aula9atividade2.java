/*Atividade 02 – Aprovação de Pedido
Objetivo
Aplicar if e else.
Tempo Estimado
20 minutos
Passo a Passo
Criar uma variável estoque.
Verificar se existe quantidade disponível.
Evidência Esperada
Demonstração correta dos dois fluxos de decisão. */
public class aula9atividade2{
    public static void main(String[]args){
        int estoque = 10;
        int pedido = 5;

        if (pedido <= estoque) {
            System.out.println("Pedido aprovado");
        } 
        else{
            System.out.println("Pedido não aprovado");
        }

    }
}