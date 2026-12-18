/*
 * AULA 17 - Interfaces e classes abstratas
 * Exercício prático 10: criar a classe Produto implementando Identificavel.
 *
 * Enunciado resumido: Produto assume o contrato Identificavel com a palavra
 * implements e fornece a sua própria versão de identificar(). Os dados
 * continuam encapsulados (private + getters), como na Aula 15.
 */
public class Produto implements Identificavel {

    private int codigo;
    private String nome;
    private double preco;

    public Produto(int codigo, String nome, double preco) {
        // Validação simples: código e preço negativos são corrigidos.
        if (codigo <= 0) {
            System.out.println("Aviso: codigo de produto invalido, corrigido para 0.");
            this.codigo = 0;
        } else {
            this.codigo = codigo;
        }
        this.nome = nome;
        if (preco < 0) {
            System.out.println("Aviso: preco negativo para '" + nome + "', corrigido para R$ 0.00.");
            this.preco = 0;
        } else {
            this.preco = preco;
        }
    }

    public int getCodigo() {
        return codigo;
    }

    public String getNome() {
        return nome;
    }

    public double getPreco() {
        return preco;
    }

    // Cumprindo o contrato: o método precisa ser public, igual ao da
    // interface. O @Override faz o compilador conferir a assinatura.
    @Override
    public String identificar() {
        return "Produto #" + codigo + ": " + nome
                + " - R$ " + String.format("%.2f", preco);
    }
}
