/*
 * AULA 17 - Interfaces e classes abstratas
 * Exercício prático 11: criar a classe Cliente implementando Identificavel.
 *
 * Enunciado resumido: Cliente não tem relação de herança com Produto, mas
 * assume o MESMO contrato Identificavel. É essa a vantagem da interface:
 * reunir pela capacidade, não pela família. Cada classe decide como se
 * identifica.
 */
public class Cliente implements Identificavel {

    private int codigo;
    private String nome;

    public Cliente(int codigo, String nome) {
        if (codigo <= 0) {
            System.out.println("Aviso: codigo de cliente invalido, corrigido para 0.");
            this.codigo = 0;
        } else {
            this.codigo = codigo;
        }
        this.nome = nome;
    }

    public int getCodigo() {
        return codigo;
    }

    public String getNome() {
        return nome;
    }

    @Override
    public String identificar() {
        return "Cliente #" + codigo + ": " + nome;
    }
}
