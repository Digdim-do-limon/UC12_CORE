/*ATIVIDADE 03 – MAPEAMENTO DO DEPÓSITO
Objetivo
Integrar Matrizes e Métodos.
Tempo Estimado
25 minutos
Contexto Profissional
O centro de distribuição da TechStore possui três corredores com três posições cada.
A equipe logística precisa visualizar rapidamente o mapa de ocupação.
Legenda
L = Livre
O = Ocupado
Requisitos
Criar uma matriz representando o depósito.
Criar um método:
exibirDeposito()
O método deverá exibir toda a estrutura.
Conhecimentos Utilizados
☑ Matrizes
☑ FOR
☑ Métodos
☑ Arrays
Evidência Esperada
Mapa completo exibido corretamente. */
public class aula12atividade3 {
    public static void main(String[] args) {
        // Criando a matriz representando o depósito
        char[][] deposito = {
            {'L', 'O', 'L'},
            {'O', 'O', 'L'},
            {'L', 'L', 'O'}
        };

        // Chamando o método para exibir o depósito
        exibirDeposito(deposito);
    }

    // Método para exibir a estrutura do depósito
    public static void exibirDeposito(char[][] deposito) {
        System.out.println("Mapa do Depósito:");
        for (int i = 0; i < deposito.length; i++) {
            for (int j = 0; j < deposito[i].length; j++) {
                System.out.print(deposito[i][j] + " ");
            }
            System.out.println(); // Nova linha após cada corredor
        }
    }
}