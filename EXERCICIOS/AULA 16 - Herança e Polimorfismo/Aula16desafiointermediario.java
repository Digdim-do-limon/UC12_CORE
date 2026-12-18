/*
 * AULA 16 - Desafio intermediário (obrigatório): Catálogo polimórfico TechStore
 *
 * Enunciado resumido: reunir equipamentos físicos e serviços de instalação
 * em um catálogo único, com pelo menos quatro itens de tipos diferentes,
 * e gerar o relatório usando polimorfismo.
 *
 * Requisitos atendidos:
 * - relação "é um tipo de" justificada: ProdutoFisico e Servico são itens
 *   do catálogo (descrição + preço + apresentar());
 * - extends, super(...) e @Override usados nas subclasses
 *   (ProdutoFisico.java e Servico.java);
 * - atributos encapsulados (private + getters);
 * - relatório sem condicionais por tipo: um único laço chama apresentar();
 * - compila e executa junto com ItemCatalogo, ProdutoFisico e Servico.
 */
import java.util.ArrayList;

public class Aula16desafiointermediario {
    public static void main(String[] args) {

        // Catálogo único: a lista guarda referências do tipo-base, então
        // aceita qualquer especialização de ItemCatalogo.
        ArrayList<ItemCatalogo> catalogo = new ArrayList<>();
        catalogo.add(new ProdutoFisico("Notebook i5 16GB", 3499.90, 4));
        catalogo.add(new ProdutoFisico("SSD 1TB NVMe", 549.90, 20));
        catalogo.add(new Servico("Instalacao e configuracao do notebook", 199.90, 2));
        catalogo.add(new Servico("Upgrade de memoria com teste", 149.90, 1));
        catalogo.add(new ProdutoFisico("Mouse sem fio", 89.90, 35));

        System.out.println("===== CATALOGO TECHSTORE =====");
        double somaPrecos = 0;
        for (ItemCatalogo item : catalogo) {
            // Polimorfismo: cada item se apresenta do seu jeito.
            System.out.println("- " + item.apresentar());
            // getPreco() é herdado, então funciona para qualquer item.
            somaPrecos += item.getPreco();
        }
        System.out.println("Total de itens: " + catalogo.size());
        System.out.println("Soma dos precos: R$ " + String.format("%.2f", somaPrecos));
    }
}
