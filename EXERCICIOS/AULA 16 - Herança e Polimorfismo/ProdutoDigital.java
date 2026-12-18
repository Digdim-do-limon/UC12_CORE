/*
 * AULA 16 - Herança e polimorfismo
 * Desafio avançado: terceira especialização do catálogo.
 *
 * Enunciado resumido: a diretoria pediu um novo tipo de item sem alterar o
 * código que percorre e apresenta o catálogo. O tipo escolhido foi o
 * produto digital (ex.: licença de software, antivírus, curso on-line):
 * ele É UM ItemCatalogo (tem descrição e preço), não tem estoque físico,
 * mas tem tamanho de download e é entregue por e-mail/link.
 *
 * Como ele respeita o mesmo contrato da classe-base (apresentar()),
 * qualquer lista de ItemCatalogo aceita um ProdutoDigital sem mudar uma
 * linha do relatório. Isso é a substituição segura do polimorfismo.
 */
public class ProdutoDigital extends ItemCatalogo {

    // Atributo próprio: tamanho do arquivo para download, em MB.
    private double tamanhoMB;

    public ProdutoDigital(String descricao, double preco, double tamanhoMB) {
        super(descricao, preco);

        // Validação: tamanho negativo não existe, corrige para zero.
        if (tamanhoMB < 0) {
            System.out.println("Aviso: tamanho negativo para '" + getDescricao()
                    + "', corrigido para 0 MB.");
            this.tamanhoMB = 0;
        } else {
            this.tamanhoMB = tamanhoMB;
        }
    }

    public double getTamanhoMB() {
        return tamanhoMB;
    }

    @Override
    public String apresentar() {
        return super.apresentar() + " | download de "
                + String.format("%.0f", tamanhoMB)
                + " MB, entregue por e-mail (sem estoque)";
    }
}
