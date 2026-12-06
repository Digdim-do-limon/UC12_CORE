/* DESAFIO DA AULA
Contexto Profissional
Você trabalha na equipe de desenvolvimento da TechStore.
O primeiro módulo do sistema será o cadastro de clientes.
Objetivo
Criar um programa que armazene:
• Nome
• CPF
• Idade
• Limite de crédito
• Cliente ativo
Requisitos Obrigatórios
☑ Utilizar String
☑ Utilizar int
☑ Utilizar double
☑ Utilizar boolean
☑ Exibir todas as informações utilizando System.out.println() */
public class aula7desafio {
    public static void main(String[] args) {
        String nome = "Maria Oliveira";
        String cpf = "123.456.789-00";
        int idade = 30;
        double limiteCredito = 5000.00;
        boolean clienteAtivo = true;

        System.out.println("Nome: " + nome);
        System.out.println("CPF: " + cpf);
        System.out.println("Idade: " + idade);
        System.out.println("Limite de crédito: R$ " + String.format("%.2f", limiteCredito));
        System.out.println("Cliente ativo: " + clienteAtivo);
    }
}