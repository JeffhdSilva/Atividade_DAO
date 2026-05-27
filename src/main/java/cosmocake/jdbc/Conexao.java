package cosmocake.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 *
 * @author Aluno
 */
public class Conexao {

    // Endereço do banco, usuário e senha
    private static final String URL = "jdbc:mysql://localhost:3306/testeDao_db";
    private static final String USER = "root";
    private static final String PASS = "Senai@118"; // senha super secreta :)

    // Método estático para que qualquer classe possa pedir uma conexão
    public static Connection getConexao() {
        try {
            // Tenta estabelecer a conexão com os dados fornecidos
            return DriverManager.getConnection(URL, USER, PASS);
        } catch (SQLException e) {
            // Se falhar (senha errada, banco desligado), lança um erro explicativo
            throw new RuntimeException("Erro ao conectar ao banco: " + e.getMessage());
        }
    }
}
