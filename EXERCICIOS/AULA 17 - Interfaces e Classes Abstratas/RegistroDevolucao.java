/*
 * AULA 17 - Interfaces e classes abstratas
 * Desafio avançado: terceira modalidade de registro.
 *
 * Enunciado resumido: a TechStore ampliou o sistema para devoluções. Como
 * a devolução também é um registro com código e validação, ela entra na
 * mesma família (extends Registro) e assume o mesmo contrato de
 * comprovante (implements Comprovante). Nenhum laço de relatório precisou
 * mudar para aceitá-la: foi só criar esta classe.
 */
public class RegistroDevolucao extends Registro implements Comprovante {

    private String produto;
    private String motivo;
    private double valorEstornado;

    public RegistroDevolucao(int codigo, String produto, String motivo, double valorEstornado) {
        super(codigo);
        this.produto = produto;
        this.motivo = motivo;
        if (valorEstornado < 0) {
            System.out.println("Aviso: valor estornado negativo, corrigido para R$ 0.00.");
            this.valorEstornado = 0;
        } else {
            this.valorEstornado = valorEstornado;
        }
    }

    public String getProduto() {
        return produto;
    }

    public String getMotivo() {
        return motivo;
    }

    public double getValorEstornado() {
        return valorEstornado;
    }

    @Override
    public String resumir() {
        return cabecalho() + " [DEVOLUCAO] " + produto
                + " | motivo: " + motivo
                + " | estorno: R$ " + String.format("%.2f", valorEstornado);
    }

    @Override
    public String gerarDescricao() {
        return resumir();
    }
}
