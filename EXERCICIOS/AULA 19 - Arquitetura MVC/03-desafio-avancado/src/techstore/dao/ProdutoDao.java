/*
 * AULA 19 - DESAFIO AVANÇADO (decisão sobre o DAO)
 *
 * Enunciado resumido: avaliar se um DAO em memória é útil e justificar.
 *
 * Justificativa: SIM, neste módulo ele é útil. O catálogo tem vários
 * produtos e alguém precisa guardar e buscar esses registros. Se essa
 * lista ficasse dentro do Controller, ele viraria depósito de dados
 * além de coordenar casos de uso. O DAO concentra o acesso aos dados
 * (salvar, listar, buscar) e, quando a TechStore passar a usar banco
 * de dados (Aula 21), troca-se a implementação sem mexer em View,
 * Controller e Model. Ele NÃO finge persistir: guarda em memória e
 * os dados somem ao fechar o programa, como o PDF orienta deixar claro.
 *
 * Esta interface é o contrato do DAO; a implementação em memória está
 * em ProdutoDaoMemoria.
 */
package techstore.dao;

import java.util.List;

import techstore.model.Produto;

public interface ProdutoDao {

    void salvar(Produto produto);

    List<Produto> listarTodos();

    // Retorna o produto com esse nome (sem diferenciar maiúsculas)
    // ou null se não existir no catálogo.
    Produto buscarPorNome(String nome);
}
