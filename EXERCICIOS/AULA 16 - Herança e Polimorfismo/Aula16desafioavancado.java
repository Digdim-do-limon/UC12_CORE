/*
 * AULA 16 - Desafio avançado (opcional): Evolução do catálogo
 *
 * Enunciado resumido: acrescentar uma terceira especialização ao catálogo
 * SEM alterar o código que percorre e apresenta os itens, com validações
 * de entrada e relatório com pelo menos seis itens.
 *
 * Terceira especialização escolhida: ProdutoDigital (licença de software),
 * em ProdutoDigital.java. Ele pode substituir a classe-base porque cumpre
 * o mesmo contrato: tem descrição, preço e sabe se apresentar. O laço do
 * relatório abaixo é o mesmo do desafio intermediário; só entrou um tipo
 * novo na lista. Nenhuma interface foi usada (isso é assunto da Aula 17).
 */
import java.util.ArrayList;

public class Aula16desafioavancado {
    public static void main(String[] args) {

        ArrayList<ItemCatalogo> catalogo = new ArrayList<>();
        catalogo.add(new ProdutoFisico("Notebook i5 16GB", 3499.90, 4));
        catalogo.add(new ProdutoFisico("SSD 1TB NVMe", 549.90, 20));
        catalogo.add(new Servico("Instalacao e configuracao do notebook", 199.90, 2));
        catalogo.add(new Servico("Upgrade de memoria com teste", 149.90, 1));
        // Novo tipo: o laço não precisou mudar para aceitar estes itens.
        catalogo.add(new ProdutoDigital("Licenca de antivirus (1 ano)", 119.90, 450));
        catalogo.add(new ProdutoDigital("Pacote Office (assinatura anual)", 299.90, 2800));

        System.out.println("===== CATALOGO TECHSTORE (com itens digitais) =====");
        for (ItemCatalogo item : catalogo) {
            System.out.println("- " + item.apresentar());
        }
        System.out.println("Total de itens: " + catalogo.size());

        // Teste das validações: dados inválidos são corrigidos com aviso
        // em vez de gerar um item com preço/estoque/duração impossíveis.
        System.out.println("\n===== TESTE DE VALIDACOES =====");
        ItemCatalogo precoInvalido = new ProdutoFisico("Produto com preco errado", -50.00, -3);
        System.out.println(precoInvalido.apresentar());

        ItemCatalogo duracaoInvalida = new Servico("Servico com duracao errada", 100.00, 0);
        System.out.println(duracaoInvalida.apresentar());

        ItemCatalogo semDescricao = new ProdutoDigital("", 59.90, -200);
        System.out.println(semDescricao.apresentar());
    }
}
