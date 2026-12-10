/*ATIVIDADE 01 – CADASTRO DE PRODUTOS TECHSTORE
Objetivo
Integrar Scanner e ArrayList.
Tempo Estimado
20 minutos
Contexto Profissional
A TechStore precisa cadastrar produtos durante a execução do sistema.
Requisitos
• Cadastrar 5 produtos.
• Utilizar Scanner.
• Utilizar ArrayList.
• Exibir todos os produtos.
Evidência Esperada
Cadastro funcional.*/
public class aula13atividade1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<String> produtos = new ArrayList<>();

        for (int i = 0; i < 5; i++) {
            System.out.print("Digite o nome do produto " + (i + 1) + ": ");
            String produto = scanner.nextLine();
            produtos.add(produto);
        }

        System.out.println("\nProdutos cadastrados:");
        for (String produto : produtos) {
            System.out.println(produto);
        }

        scanner.close();
    }
}

