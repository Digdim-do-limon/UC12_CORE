/*Atividade 2 – Loja Virtual
Objetivo:
Criar variáveis referentes a um produto.
Informações:
• Nome do produto
• Preço
• Quantidade em estoque
• Produto ativo
Tempo estimado: 20 minutos */
public class aula7atividade2 {
    public static void main(String[] args) {
        String nomeProduto = "Notebook";
        double preco = 3500.00;
        int quantidadeEstoque = 10;
        boolean produtoAtivo = true;

        System.out.println("Nome do produto: " + nomeProduto);
        System.out.println("Preço: R$ " + String.format("%.2f", preco));
        System.out.println("Quantidade em estoque: " + quantidadeEstoque);
        System.out.println("Produto ativo: " + produtoAtivo);
    }
}