/*
 * AULA 17 - Desafio intermediário (obrigatório): Central de comprovantes
 *
 * Enunciado resumido: padronizar a emissão textual de comprovantes de venda
 * e de serviço, reunindo pelo menos quatro operações de tipos diferentes e
 * gerando um relatório único por um contrato comum.
 *
 * Decisão de modelagem: foi criada a interface Comprovante (contrato com um
 * único método, gerarDescricao()) porque venda e serviço NÃO são uma
 * família com estado comum; eles só compartilham a capacidade de gerar uma
 * descrição. A rotina de relatório depende só do contrato, não dos tipos
 * concretos, então uma modalidade nova entra sem reescrever o laço.
 */
import java.util.ArrayList;

public class Aula17desafiointermediario {
    public static void main(String[] args) {

        // A lista é do tipo da interface: aceita qualquer classe que
        // implemente Comprovante.
        ArrayList<Comprovante> comprovantes = new ArrayList<>();
        comprovantes.add(new Venda("Notebook i5 16GB", 3499.90));
        comprovantes.add(new Servico("Instalacao e configuracao", 2, 199.90));
        comprovantes.add(new Venda("Mouse sem fio", 89.90));
        comprovantes.add(new Servico("Upgrade de memoria com teste", 1, 149.90));

        System.out.println("===== CENTRAL DE COMPROVANTES TECHSTORE =====");
        for (Comprovante comprovante : comprovantes) {
            // Mesma chamada para todos; cada objeto monta sua descrição.
            System.out.println("- " + comprovante.gerarDescricao());
        }
        System.out.println("Total de comprovantes: " + comprovantes.size());
    }
}
