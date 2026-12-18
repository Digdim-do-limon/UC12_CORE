/*
 * AULA 21 - EXERCÍCIOS PRÁTICOS 17 A 21 + DESAFIO INTERMEDIÁRIO:
 * PRIMEIRA CONEXÃO TECHSTORE (obrigatório)
 *
 * Enunciado resumido: programa Java Maven que conecta ao MySQL,
 * consulta e apresenta os produtos com PreparedStatement e ResultSet,
 * usando try-with-resources, tratando SQLException e mantendo as
 * credenciais fora do código (variáveis de ambiente DB_USER e
 * DB_PASSWORD, exercício 17). Também cobre as integradoras 18.1
 * (diagnóstico da primeira conexão) e 18.2 (consulta de catálogo
 * persistente).
 *
 * Antes de executar:
 *   1) MySQL iniciado e script banco/techstore_aula21.sql executado;
 *   2) variáveis DB_USER e DB_PASSWORD configuradas no ambiente
 *      (nunca grave a senha no código, no README ou no GitHub);
 *   3) dependência Connector/J baixada pelo Maven (pom.xml).
 * Execução: opção Run do VS Code com suporte a Maven e Java.
 */
package techstore;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class PrimeiraConexao {

    public static void main(String[] args) {
        // URL JDBC: protocolo jdbc:mysql, host, porta padrão 3306 e banco.
        String url = "jdbc:mysql://localhost:3306/techstore_aula21";
        String usuario = System.getenv("DB_USER");
        String senha = System.getenv("DB_PASSWORD");

        if (usuario == null || senha == null) {
            System.out.println("Configure DB_USER e DB_PASSWORD no ambiente.");
            return;
        }

        // Consulta parametrizada: o "?" recebe o valor separadamente,
        // sem concatenar texto no SQL (proteção contra injeção de SQL).
        String sql = "SELECT id, nome, estoque FROM produtos "
                + "WHERE estoque >= ? ORDER BY id";

        // try-with-resources fecha Connection e PreparedStatement
        // automaticamente, inclusive se acontecer um erro.
        try (Connection conexao = DriverManager.getConnection(url, usuario, senha);
             PreparedStatement consulta = conexao.prepareStatement(sql)) {

            consulta.setInt(1, 0); // parâmetro do primeiro "?"

            // executeQuery devolve um ResultSet com as linhas do SELECT.
            try (ResultSet resultado = consulta.executeQuery()) {
                System.out.println("Conexão estabelecida.");
                System.out.println("Produtos cadastrados:");
                while (resultado.next()) { // avança o cursor linha a linha
                    System.out.println(resultado.getInt("id") + " | "
                            + resultado.getString("nome") + " | estoque: "
                            + resultado.getInt("estoque"));
                }
            }
        } catch (SQLException erro) {
            // Mensagem útil para diagnóstico, sem revelar a senha.
            System.out.println("Falha no acesso ao banco: " + erro.getMessage());
        }
    }
}
