/*aula8desafio DESAFIO DA AULA
Contexto Profissional
A TechStore deseja automatizar a concessão de desconto para clientes especiais.
Objetivo
Criar um programa que:
• Receba valor da compra.
• Verifique se o cliente está ativo.
• Analise se o valor da compra é superior a R$ 1.000,00.
• Informe se o desconto será aprovado.
Requisitos Obrigatórios
☑ Utilizar variável double.
☑ Utilizar variável boolean.
☑ Utilizar operador relacional.
☑ Utilizar operador lógico.
☑ Exibir o resultado final.
 */
public class aula8desafio {
    public static void main(String[] args) {
        double valorCompra = 1200.0; // Valor da compra
        boolean clienteAtivo = true; // Status do cliente

        // Verificar se o cliente está ativo e o valor da compra é superior a R$ 1.000,00
        boolean descontoAprovado = clienteAtivo && valorCompra > 1000.0;

        // Exibir o resultado final
        System.out.println("Desconto aprovado: " + descontoAprovado);
    }
}
    
