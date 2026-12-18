/*
 * AULA 17 - Interfaces e classes abstratas
 * Exercícios práticos 17 e 18: subclasse RegistroVenda implementando resumir().
 *
 * Enunciado resumido: RegistroVenda herda código e validação da classe
 * abstrata Registro (extends) e cumpre a obrigação de implementar resumir().
 * Ela também implementa o contrato Comprovante, mostrando que uma classe
 * estende UMA classe, mas pode implementar interfaces ao mesmo tempo
 * (usado no desafio avançado).
 */
public class RegistroVenda extends Registro implements Comprovante {

    private String produto;
    private double valor;

    public RegistroVenda(int codigo, String produto, double valor) {
        // Inicializa o código (com validação) na classe abstrata.
        super(codigo);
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

    // Implementação obrigatória do método abstrato de Registro.
    @Override
    public String resumir() {
        return cabecalho() + " [VENDA] " + produto
                + " - R$ " + String.format("%.2f", valor);
    }

    // Contrato Comprovante: reaproveita o resumo, sem duplicar a montagem.
    @Override
    public String gerarDescricao() {
        return resumir();
    }
}
