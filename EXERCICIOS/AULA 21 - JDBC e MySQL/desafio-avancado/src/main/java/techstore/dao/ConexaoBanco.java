/*
 * AULA 21 - DESAFIO AVANÇADO: CATÁLOGO PERSISTENTE COM DAO
 *
 * Responsabilidade única: abrir a conexão JDBC com o MySQL.
 * Fica no pacote dao, longe da View: um botão Swing nunca deve abrir
 * conexão diretamente. Credenciais vêm das variáveis de ambiente
 * DB_USER e DB_PASSWORD, nunca do código-fonte.
 */
package techstore.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexaoBanco {

    private static final String URL =
            "jdbc:mysql://localhost:3306/techstore_aula21";

    public static Connection conectar() throws SQLException {
        String usuario = System.getenv("DB_USER");
        String senha = System.getenv("DB_PASSWORD");

        if (usuario == null || senha == null) {
            throw new SQLException(
                    "Configure DB_USER e DB_PASSWORD no ambiente.");
        }

        return DriverManager.getConnection(URL, usuario, senha);
    }
}
