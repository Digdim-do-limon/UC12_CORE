/*
 * AULA 16 - Herança e polimorfismo
 * Exercícios práticos 20 e 21: criar outra subclasse de ItemCatalogo,
 * desta vez para um serviço, sobrescrevendo apresentar().
 *
 * Enunciado resumido: um serviço (ex.: instalação) também é um item do
 * catálogo, mas não tem estoque; em vez disso, tem duração estimada.
 * É a segunda especialização da mesma superclasse.
 */
public class Servico extends ItemCatalogo {

    // Atributo próprio do serviço: quanto tempo leva para executar.
    private int duracaoHoras;

    public Servico(String descricao, double preco, int duracaoHoras) {
        // Inicializa descrição e preço na superclasse.
        super(descricao, preco);

        // Validação: duração precisa ser positiva; o mínimo é 1 hora.
        if (duracaoHoras <= 0) {
            System.out.println("Aviso: duracao invalida para '" + descricao
                    + "', corrigida para 1 hora.");
            this.duracaoHoras = 1;
        } else {
            this.duracaoHoras = duracaoHoras;
        }
    }

    public int getDuracaoHoras() {
        return duracaoHoras;
    }

    // Sobrescrita com a informação específica do serviço: como ele é
    // executado e quanto tempo leva. Quem chama apresentar() não precisa
    // saber se o item é produto ou serviço (polimorfismo).
    @Override
    public String apresentar() {
        return super.apresentar() + " | servico executado em ate "
                + duracaoHoras + "h (sem estoque)";
    }
}
