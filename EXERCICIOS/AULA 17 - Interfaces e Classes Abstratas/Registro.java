/*
 * AULA 17 - Interfaces e classes abstratas
 * Exercícios práticos 14, 15, 16 e 22: classe abstrata Registro.
 *
 * Enunciado resumido: registros de venda, de serviço e de devolução são
 * uma FAMÍLIA: todos têm código e a mesma regra de validação. Quando há
 * estado e comportamento compartilhados de verdade, a classe abstrata é a
 * ferramenta certa (diferente da interface, que só define o contrato).
 *
 * Por ser abstract, ninguém cria um Registro "genérico" com new Registro():
 * só existem registros concretos (venda, serviço, devolução). O construtor
 * existe para inicializar a parte herdada pelas subclasses.
 */
public abstract class Registro {

    // Estado compartilhado pela família inteira, encapsulado.
    private int codigo;

    public Registro(int codigo) {
        // Exercício 22: validação de código positivo no construtor.
        // Como a validação fica aqui, TODAS as subclasses herdam a regra
        // sem repetir o if em cada uma.
        if (codigo <= 0) {
            System.out.println("Aviso: codigo de registro deve ser positivo, corrigido para 0.");
            this.codigo = 0;
        } else {
            this.codigo = codigo;
        }
    }

    // Método concreto: já vem pronto para todas as subclasses.
    public int getCodigo() {
        return codigo;
    }

    // Outro método concreto, reaproveitado pelas subclasses.
    public String cabecalho() {
        return "Registro #" + codigo;
    }

    // Método abstrato: declara a OBRIGAÇÃO, sem corpo. Cada subclasse
    // concreta é obrigada a implementar resumir() do seu jeito; se
    // esquecer, o código nem compila.
    public abstract String resumir();
}
