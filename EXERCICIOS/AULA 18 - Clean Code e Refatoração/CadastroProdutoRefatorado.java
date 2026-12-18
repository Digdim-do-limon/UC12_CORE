/*
 * AULA 18 - Clean Code: organização, legibilidade e refatoração
 * Atividade integradora 17.1: revisão de um cadastro.
 *
 * Enunciado resumido: o cadastro antigo concentrava entrada, validação e
 * apresentação no mesmo método. Aqui cada responsabilidade ficou em um
 * método com nome claro:
 * - validarDados(): só confere as regras de entrada;
 * - cadastrar(): só adiciona na lista se os dados forem válidos;
 * - exibirRelatorio(): só apresenta o resultado.
 * Com essa separação, trocar a entrada (ex.: ler com Scanner, como na
 * Aula 14) não exige mexer na validação nem no relatório.
 *
 * Os dados válidos continuam processados da mesma maneira; o cadastro
 * inválido de teste é recusado com aviso, sem entrar na lista.
 */
import java.util.ArrayList;

public class CadastroProdutoRefatorado {

    // Validação isolada: nome preenchido, preço e estoque não negativos.
    public static boolean validarDados(String nome, double preco, int quantidadeEmEstoque) {
        if (nome == null || nome.isEmpty()) {
            return false;
        }
        if (preco < 0) {
            return false;
        }
        if (quantidadeEmEstoque < 0) {
            return false;
        }
        return true;
    }

    // Cadastro: usa a validação e só então cria o objeto.
    public static void cadastrar(ArrayList<ProdutoRefatorado> produtos, String nome,
                                 double preco, int quantidadeEmEstoque) {
        if (!validarDados(nome, preco, quantidadeEmEstoque)) {
            System.out.println("Cadastro recusado (dados invalidos): '" + nome + "'");
            return;
        }
        produtos.add(new ProdutoRefatorado(nome, preco, quantidadeEmEstoque));
    }

    // Apresentação isolada: percorre a lista e imprime.
    public static void exibirRelatorio(ArrayList<ProdutoRefatorado> produtos) {
        System.out.println("===== PRODUTOS CADASTRADOS =====");
        for (ProdutoRefatorado produto : produtos) {
            System.out.println("- " + produto.apresentar());
        }
        System.out.println("Total cadastrado: " + produtos.size());
    }

    public static void main(String[] args) {
        ArrayList<ProdutoRefatorado> produtos = new ArrayList<>();

        cadastrar(produtos, "Mouse gamer", 149.90, 12);
        cadastrar(produtos, "Teclado mecanico", 299.90, 5);
        cadastrar(produtos, "Monitor 24 polegadas", 899.90, 20);
        // Caso inválido de teste: preço negativo não entra no cadastro.
        cadastrar(produtos, "Produto com preco errado", -10.00, 3);

        exibirRelatorio(produtos);
    }
}
