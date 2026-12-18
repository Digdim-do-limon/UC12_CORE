/*
 * AULA 17 - Interfaces e classes abstratas
 * Atividade integradora 14.1 / desafio intermediário: venda como comprovante.
 *
 * Enunciado resumido: a classe Venda implementa o contrato Comprovante,
 * guardando seus dados encapsulados e gerando a descrição da venda.
 */
public class Venda implements Comprovante {

    private String produto;
    private double valor;

    public Venda(String produto, double valor) {
        this.produto = produto;
        if (valor < 0) {
            System.out.println("Aviso: valor de venda negativo, corrigido para R$ 0.00.");
            this.valor = 0;
        } else {
            this.valor = valor;
        }
    }

    public String getProduto() {
        return produto;
    }

    public double getValor() {
        return valor;
    }

    @Override
    public String gerarDescricao() {
        return "VENDA - " + produto + " | valor: R$ " + String.format("%.2f", valor);
    }
}
