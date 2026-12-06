/*aula8atividade3 Atividade 03 – Liberação de Benefício
Objetivo
Utilizar operadores lógicos.
Tempo Estimado
20 minutos
Passo a Passo
Criar:
• Cliente ativo
• Valor de compra
A aprovação ocorrerá quando:
clienteAtivo && valorCompra > 1000
Evidência Esperada
Expressão lógica executada corretamente. */
public class aula8atividade3 {
    public static void main(String[] args) {
        boolean clienteAtivo = true;
        double valorCompra = 1500.0;

        // Verificar se o cliente está ativo e o valor da compra é maior que 1000
        boolean aprovacao = clienteAtivo && valorCompra > 1000;
        System.out.println("Aprovação do benefício: " + aprovacao);
    }
}