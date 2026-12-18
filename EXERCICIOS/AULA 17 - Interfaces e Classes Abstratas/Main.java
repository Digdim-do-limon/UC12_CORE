/*
 * AULA 17 - Interfaces e classes abstratas
 * Exercícios práticos 12, 13, 20 e 23 + atividade integradora 14.2.
 *
 * Enunciado resumido: instanciar Produto e Cliente chamando identificar(),
 * guardar os dois em uma lista de Identificavel, demonstrar polimorfismo
 * com referências Registro e registrar testes válidos e inválidos.
 */
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        // Exercício 12: instanciar as duas classes e chamar identificar().
        Produto mouse = new Produto(1, "Mouse gamer", 149.90);
        Cliente cliente = new Cliente(101, "Cliente exemplo");

        System.out.println("== Identificacao individual ==");
        System.out.println(mouse.identificar());
        System.out.println(cliente.identificar());

        // Exercício 13: lista da INTERFACE. Produto e Cliente não têm
        // herança entre si, mas os dois cabem na mesma lista porque os dois
        // cumprem o contrato Identificavel. O laço não sabe (nem precisa
        // saber) qual é qual: chama identificar() e cada um responde.
        ArrayList<Identificavel> identificaveis = new ArrayList<>();
        identificaveis.add(mouse);
        identificaveis.add(cliente);
        identificaveis.add(new Produto(2, "Teclado mecanico", 299.90));
        identificaveis.add(new Cliente(102, "Outra cliente exemplo"));

        System.out.println("\n== Lista de Identificavel (polimorfismo por interface) ==");
        for (Identificavel item : identificaveis) {
            System.out.println(item.identificar());
        }

        // Exercício 20 + integradora 14.2: polimorfismo com referências da
        // classe abstrata. A lista é de Registro, mas cada objeto resume do
        // seu jeito. Repare: não dá para criar um Registro genérico:
        //     Registro generico = new Registro(999); // NAO compila: abstract
        // Só existem registros concretos, que é exatamente a intenção.
        ArrayList<Registro> registros = new ArrayList<>();
        registros.add(new RegistroVenda(1, "Notebook i5 16GB", 3499.90));
        registros.add(new RegistroServico(2, "Instalacao e configuracao", 199.90));
        registros.add(new RegistroVenda(3, "SSD 1TB NVMe", 549.90));

        System.out.println("\n== Registros especializados (polimorfismo por classe abstrata) ==");
        for (Registro registro : registros) {
            System.out.println(registro.resumir());
        }

        // Exercício 23: testes válidos e inválidos documentados.
        // Válido: código positivo é aceito sem aviso (ver lista acima).
        // Inválido: código zero/negativo dispara o aviso da validação e é
        // corrigido para 0, sem quebrar o programa.
        System.out.println("\n== Teste invalido: codigo negativo ==");
        Registro registroInvalido = new RegistroVenda(-5, "Produto de teste", 10.00);
        System.out.println(registroInvalido.resumir());

        System.out.println("\n== Teste invalido: valor negativo ==");
        Registro servicoInvalido = new RegistroServico(9, "Servico de teste", -80.00);
        System.out.println(servicoInvalido.resumir());
    }
}
