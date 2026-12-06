/*DESAFIO INTERMEDIÁRIO
MAPA DE OCUPAÇÃO DO CENTRO DE DISTRIBUIÇÃO
Contexto Profissional
A TechStore ampliou seu centro de distribuição e precisa monitorar a ocupação das posições de 
armazenagem.
Cada posição pode estar:
L = Livre
O = Ocupada
A equipe de logística deseja visualizar rapidamente o mapa completo do depósito.
Objetivo
Criar um sistema capaz de exibir a matriz representando o depósito.
Requisitos Obrigatórios
• Criar matriz 4x4.
• Utilizar FOR aninhado.
• Criar método para exibir a matriz.
• Exibir o mapa completo.
Conhecimentos Integrados
☑ Variáveis
☑ FOR
☑ Arrays
☑ Matrizes
☑ Métodos
☑ Modularização
Evidências Esperadas
☑ Matriz criada.
☑ Método criado.
☑ Estrutura exibida corretamente */


public class desafiointermediario {
    public static void main(String[] args) {
        // Criando a matriz representando o depósito 4x4
        char[][] deposito = {
            {'L', 'O', 'L', 'O'},
            {'O', 'L', 'O', 'L'},
            {'L', 'L', 'O', 'O'},
            {'O', 'L', 'L', 'L'}
        };

        // Chamando o método para exibir o depósito
        exibirDeposito(deposito);
    }

    // Método para exibir a estrutura do depósito
    public static void exibirDeposito(char[][] deposito) {
        System.out.println("Mapa do Depósito 4x4:");
        for (int i = 0; i < deposito.length; i++) {
            for (int j = 0; j < deposito[i].length; j++) {
                System.out.print(deposito[i][j] + " ");
            }
            System.out.println(); // Nova linha após cada corredor
        }
    }
}