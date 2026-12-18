/*
 * AULA 19 - EXERCÍCIO PRÁTICO 11 (exemplo executável de MVC em terminal)
 *
 * Enunciado resumido: criar uma View textual para exibir mensagens.
 *
 * Papel no MVC: VIEW. Só apresenta informações no terminal. Não decide
 * se uma venda é válida e não altera o estoque (exercício 15: é o
 * Controller quem chama vender() no Model; a View apenas mostra o
 * resultado que recebe pronto).
 */
public class ProdutoView {

    // Único trabalho da View nesta etapa: mostrar a mensagem recebida.
    public void mostrar(String mensagem) {
        System.out.println(mensagem);
    }
}
