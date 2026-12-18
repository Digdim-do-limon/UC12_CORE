/*
 * AULA 21 - DESAFIO AVANÇADO: CATÁLOGO PERSISTENTE COM DAO
 *
 * Papel: DAO (Data Access Object). Concentra as operações de acesso
 * aos dados da tabela produtos: inserir e listar. É a evolução do DAO
 * em memória da Aula 19: a interface de uso continua parecida, mas
 * agora os registros sobrevivem ao fechamento do programa.
 *
 * Segurança: todo valor vai por parâmetro "?" do PreparedStatement,
 * nunca concatenado no SQL. Recursos fechados com try-with-resources.
 */
package techstore.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import techstore.model.Produto;

public class ProdutoDao {

    // INSERT parametrizado. Retorna quantas linhas foram afetadas.
    public int inserir(Produto produto) throws SQLException {
        String sql = "INSERT INTO produtos (nome, estoque) VALUES (?, ?)";

        try (Connection conexao = ConexaoBanco.conectar();
             PreparedStatement comando = conexao.prepareStatement(sql)) {

            comando.setString(1, produto.getNome());
            comando.setInt(2, produto.getEstoque());

            // executeUpdate: comandos que alteram dados (INSERT etc.).
            return comando.executeUpdate();
        }
    }

    // SELECT parametrizado, devolvendo os registros como objetos Produto.
    public List<Produto> listarTodos() throws SQLException {
        String sql = "SELECT id, nome, estoque FROM produtos ORDER BY id";
        List<Produto> produtos = new ArrayList<>();

        try (Connection conexao = ConexaoBanco.conectar();
             PreparedStatement consulta = conexao.prepareStatement(sql);
             ResultSet resultado = consulta.executeQuery()) {

            while (resultado.next()) {
                produtos.add(new Produto(
                        resultado.getInt("id"),
                        resultado.getString("nome"),
                        resultado.getInt("estoque")));
            }
        }

        return produtos;
    }
}
