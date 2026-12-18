/*
 * AULA 16 - Herança e polimorfismo
 * Exercícios práticos 13 a 16: criar ProdutoFisico estendendo ItemCatalogo.
 *
 * Enunciado resumido: um produto físico é um item do catálogo que, além de
 * descrição e preço (herdados), possui estoque. A palavra extends cria a
 * relação de herança; super(...) inicializa a parte herdada.
 */
public class ProdutoFisico extends ItemCatalogo {

    // Atributo próprio da subclasse: serviço não tem estoque, produto sim.
    private int estoque;

    public ProdutoFisico(String descricao, double preco, int estoque) {
        // super(...) chama o construtor da superclasse e precisa ser a
        // PRIMEIRA instrução do construtor. Sem isso, o Java tentaria chamar
        // um construtor sem argumentos de ItemCatalogo, que não existe.
        super(descricao, preco);

        // Validação: estoque negativo não faz sentido, corrige para zero.
        if (estoque < 0) {
            System.out.println("Aviso: estoque negativo para '" + descricao
                    + "', corrigido para 0.");
            this.estoque = 0;
        } else {
            this.estoque = estoque;
        }
    }

    public int getEstoque() {
        return estoque;
    }

    // Sobrescrita: mesma assinatura do método da superclasse, comportamento
    // especializado. O @Override faz o compilador conferir se a assinatura
    // está igual; se errar um parâmetro, ele avisa em vez de criar um método
    // novo sem querer (isso seria sobrecarga, não sobrescrita).
    @Override
    public String apresentar() {
        // super.apresentar() reaproveita a parte comum (descrição e preço)
        // e aqui só acrescentamos a informação específica: o estoque.
        // Repare que não acessamos descricao/preco direto: eles são private
        // na superclasse, por isso usamos o método herdado.
        return super.apresentar() + " | estoque: " + estoque + " un.";
    }
}
