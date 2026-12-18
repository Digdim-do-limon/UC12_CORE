/*
 * AULA 17 - Interfaces e classes abstratas
 * Atividade integradora 14.1 / desafio intermediário: serviço como comprovante.
 *
 * Enunciado resumido: a classe Servico implementa o mesmo contrato
 * Comprovante da Venda, mas com seus próprios dados (nome, duração e valor)
 * e sua própria forma de montar a descrição.
 */
public class Servico implements Comprovante {

    private String nome;
    private int duracaoHoras;
    private double valor;

    public Servico(String nome, int duracaoHoras, double valor) {
        this.nome = nome;
        if (duracaoHoras <= 0) {
            System.out.println("Aviso: duracao invalida para '" + nome + "', corrigida para 1 hora.");
            this.duracaoHoras = 1;
        } else {
            this.duracaoHoras = duracaoHoras;
        }
        if (valor < 0) {
            System.out.println("Aviso: valor de servico negativo, corrigido para R$ 0.00.");
            this.valor = 0;
        } else {
            this.valor = valor;
        }
    }

    public String getNome() {
        return nome;
    }

    public int getDuracaoHoras() {
        return duracaoHoras;
    }

    public double getValor() {
        return valor;
    }

    @Override
    public String gerarDescricao() {
        return "SERVICO - " + nome + " (" + duracaoHoras + "h)"
                + " | valor: R$ " + String.format("%.2f", valor);
    }
}
