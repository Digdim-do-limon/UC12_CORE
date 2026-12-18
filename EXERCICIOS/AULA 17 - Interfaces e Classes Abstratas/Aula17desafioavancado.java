/*
 * AULA 17 - Desafio avançado (opcional): Plataforma extensível de registros
 *
 * Enunciado resumido: acrescentar uma terceira modalidade de registro
 * (devolução), usando classe abstrata apenas onde há justificativa real,
 * testar entradas inválidas e gerar relatório polimórfico.
 *
 * Justificativa da classe abstrata: venda, serviço e devolução compartilham
 * de verdade o código de identificação e a regra "código positivo". Esse
 * estado + validação comum fica em Registro; o que muda (resumo de cada
 * modalidade) é o método abstrato resumir(). Já o contrato de comprovante
 * continua sendo a interface Comprovante, porque gerar descrição é uma
 * capacidade, não um estado compartilhado.
 *
 * Como incluir um QUARTO tipo sem modificar o laço principal: criar uma
 * nova classe (ex.: RegistroTroca extends Registro implements Comprovante),
 * implementar resumir() e gerarDescricao() e adicionar o objeto na lista.
 * O laço abaixo chama gerarDescricao() pelo contrato e não conhece nenhum
 * tipo concreto, então continua igual. (Sem MVC/Swing: assuntos futuros.)
 */
import java.util.ArrayList;

public class Aula17desafioavancado {
    public static void main(String[] args) {

        // Três modalidades na mesma lista, pelo contrato Comprovante.
        ArrayList<Comprovante> registros = new ArrayList<>();
        registros.add(new RegistroVenda(1, "Notebook i5 16GB", 3499.90));
        registros.add(new RegistroServico(2, "Instalacao e configuracao", 199.90));
        registros.add(new RegistroDevolucao(3, "Mouse sem fio", "defeito no clique", 89.90));
        registros.add(new RegistroVenda(4, "SSD 1TB NVMe", 549.90));

        System.out.println("===== PLATAFORMA DE REGISTROS TECHSTORE =====");
        for (Comprovante registro : registros) {
            System.out.println("- " + registro.gerarDescricao());
        }
        System.out.println("Total de registros: " + registros.size());

        // Testes de entradas inválidas: a validação herdada de Registro
        // (código positivo) e a de cada subclasse (valor não negativo)
        // avisam e corrigem, sem derrubar o programa.
        System.out.println("\n===== TESTES DE ENTRADAS INVALIDAS =====");
        Comprovante codigoInvalido = new RegistroDevolucao(0, "Teclado", "arrependimento", 299.90);
        System.out.println(codigoInvalido.gerarDescricao());

        Comprovante valorInvalido = new RegistroVenda(5, "Produto de teste", -10.00);
        System.out.println(valorInvalido.gerarDescricao());
    }
}
