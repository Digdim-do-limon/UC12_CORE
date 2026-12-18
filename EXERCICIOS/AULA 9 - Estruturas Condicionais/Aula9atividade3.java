/* Atividade 03 – Classificação de Cliente
Objetivo: aplicar else if.
Passo a Passo: classificar o cliente em Ouro, Prata ou Bronze
com base no valor acumulado de compras.
Evidência Esperada: classificação funcionando corretamente. */
public class Aula9atividade3 {
    public static void main(String[] args) {
        // Valor acumulado de compras do cliente (troque para testar as outras faixas)
        double compras = 4500;

        // Testa da maior faixa para a menor:
        // quem tem R$ 5.000 ou mais é Ouro, quem tem R$ 2.000 ou mais é Prata
        if (compras >= 5000) {
            System.out.println("Cliente Ouro");
        } else if (compras >= 2000) {
            System.out.println("Cliente Prata");
        } else {
            // O else pega todos os casos que sobraram (abaixo de R$ 2.000)
            System.out.println("Cliente Bronze");
        }
    }
}
