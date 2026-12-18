/*
 * AULA 17 - Interfaces e classes abstratas
 * Exercício prático 19: segunda subclasse, RegistroServico.
 *
 * Enunciado resumido: mesmo padrão do RegistroVenda (herda código e
 * validação, implementa resumir()), mas com os dados próprios de um
 * serviço. Com duas subclasses dá para demonstrar o polimorfismo por
 * referências Registro (exercício 20, no Main).
 */
public class RegistroServico extends Registro implements Comprovante {

    private String servico;
    private double valor;

    public RegistroServico(int codigo, String servico, double valor) {
        super(codigo);
        this.servico = servico;
        if (valor < 0) {
            System.out.println("Aviso: valor de servico negativo, corrigido para R$ 0.00.");
            this.valor = 0;
        } else {
            this.valor = valor;
        }
    }

    public String getServico() {
        return servico;
    }

    public double getValor() {
        return valor;
    }

    @Override
    public String resumir() {
        return cabecalho() + " [SERVICO] " + servico
                + " - R$ " + String.format("%.2f", valor);
    }

    @Override
    public String gerarDescricao() {
        return resumir();
    }
}
