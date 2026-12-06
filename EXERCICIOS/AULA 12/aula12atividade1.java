/*TIVIDADE 01 – BIBLIOTECA DE MÉTODOS DA TECHSTORE
Objetivo
Praticar criação e utilização de métodos.
Tempo Estimado
15 minutos
Contexto Profissional
A equipe de desenvolvimento da TechStore percebeu que várias funcionalidades estão sendo 
repetidas em diferentes programas.
Para reduzir retrabalho, foi solicitado o desenvolvimento de uma pequena biblioteca de métodos 
reutilizáveis.
Requisitos
Criar os métodos:
exibirBoasVindas()
exibirNomeEmpresa()
exibirVersaoSistema()
Todos os métodos deverão ser chamados a partir do main.
Conhecimentos Utilizados
☑ Métodos
☑ Variáveis
☑ Saída de Dados
Evidência Esperada
Execução correta dos três métodos */
public class aula12atividade1 {
    public static void main(String[] args) {
        // Chamando os métodos
        exibirBoasVindas();
        exibirNomeEmpresa();
        exibirVersaoSistema();
    }

    // Método para exibir mensagem de boas-vindas
    public static void exibirBoasVindas() {
        System.out.println("Bem-vindo à TechStore!");
    }

    // Método para exibir o nome da empresa
    public static void exibirNomeEmpresa() {
        System.out.println("Nome da Empresa: TechStore");
    }

    // Método para exibir a versão do sistema
    public static void exibirVersaoSistema() {
        System.out.println("Versão do Sistema: 1.0.0");
    }
}