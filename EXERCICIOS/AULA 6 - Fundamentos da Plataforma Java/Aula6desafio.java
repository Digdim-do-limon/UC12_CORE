/*DESAFIO DA AULA
Perfil do Desenvolvedor
Criar um programa que apresente o seguinte resultado:
PERFIL DO DESENVOLVEDOR
Nome:
Cidade:
Curso:
Objetivo Profissional:
********************************
Requisitos:
• Utilizar múltiplos comandos System.out.println().
• Executar sem erros.
• Organizar adequadamente a saída. */

public class Aula6desafio {
    public static void main(String[] args) {
        // Título do perfil
        System.out.println("PERFIL DO DESENVOLVEDOR");

        // Informações do desenvolvedor, uma por linha
        System.out.println("Nome: João Silva");
        System.out.println("Cidade: São Paulo");
        System.out.println("Curso: Técnico em Desenvolvimento de Sistemas");
        System.out.println("Objetivo Profissional: Desenvolvedor de Software");

        // Linha de asteriscos para fechar a apresentação
        System.out.println("********************************");
    }
}
