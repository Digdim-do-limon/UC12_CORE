/*
10. DESAFIO AVANÇADO
PAINEL GERENCIAL DE OCUPAÇÃO DO DEPÓSITO
Contexto Profissional
Após visualizar o mapa de ocupação do depósito, a gerência deseja informações mais 
detalhadas.
Agora o sistema precisa analisar automaticamente a ocupação do centro de distribuição e gerar 
indicadores operacionais.
Objetivo
Transformar a matriz em um painel gerencial de apoio à logística.
Regras
A matriz continuará utilizando:
L = Livre
O = Ocupado
O sistema deverá:
• Exibir o mapa.
• Contar posições livres.
• Contar posições ocupadas.
• Calcular percentual de ocupação.
• Exibir relatório consolidado.
Exemplo Esperado
POSIÇÕES LIVRES: 6
POSIÇÕES OCUPADAS: 10
OCUPAÇÃO: 62.5%
Requisitos Adicionais
Criar os métodos:
exibirDeposito()
contarLivres()
contarOcupadas()
exibirResumo()
Conhecimentos Integrados
☑ Métodos
☑ Parâmetros
☑ Retorno
☑ Matrizes
☑ FOR
☑ IF
☑ Contadores
☑ Operadores
☑ Modularização
Evidências Esperadas
☑ Relatório completo gerado.
☑ Métodos reutilizados.
☑ Matrizes processadas corretamente.
☑ Programa executado sem erros.
 */
public class desafioavancado {
    public static void main(String[] args) {
        // Criando a matriz representando o depósito 4x4
        char[][] deposito = {
            {'L', 'O', 'L', 'O'},
            {'O', 'L', 'O', 'L'},
            {'L', 'L', 'O', 'O'},
            {'O', 'L', 'L', 'L'}
        };

        // Chamando os métodos para exibir o depósito e gerar o relatório
        exibirDeposito(deposito);
        int livres = contarLivres(deposito);
        int ocupadas = contarOcupadas(deposito);
        exibirResumo(livres, ocupadas);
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

    // Método para contar posições livres
    public static int contarLivres(char[][] deposito) {
        int contadorLivres = 0;
        for (int i = 0; i < deposito.length; i++) {
            for (int j = 0; j < deposito[i].length; j++) {
                if (deposito[i][j] == 'L') {
                    contadorLivres++;
                }
            }
        }
        return contadorLivres;
    }

    // Método para contar posições ocupadas
    public static int contarOcupadas(char[][] deposito) {
        int contadorOcupadas = 0;
        for (int i = 0; i < deposito.length; i++) {
            for (int j = 0; j < deposito[i].length; j++) {
                if (deposito[i][j] == 'O') {
                    contadorOcupadas++;
                }
            }
        }
        return contadorOcupadas;
    }

    // Método para exibir o resumo do relatório
    public static void exibirResumo(int livres, int ocupadas) {
        int totalPosicoes = livres + ocupadas;
        double percentualOcupacao = (double) ocupadas / totalPosicoes * 100;

        System.out.println("RELATÓRIO DE OCUPAÇÃO:");
        System.out.println("POSIÇÕES LIVRES: " + livres);
        System.out.println("POSIÇÕES OCUPADAS: " + ocupadas);
        System.out.printf("OCUPAÇÃO: %.1f%%%n", percentualOcupacao);
    }
}