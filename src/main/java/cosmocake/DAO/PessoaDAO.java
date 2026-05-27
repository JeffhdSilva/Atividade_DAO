package cosmocake.DAO;

import cosmocake.jdbc.Conexao;
import cosmocake.model.Pessoa;
import java.sql.Connection;
import java.sql.PreparedStatement;
import javax.swing.JOptionPane;

/**
 *
 * @author Aluno
 */
public class PessoaDAO {

    // Método que recebe o objeto 'Pessoa' preenchido para salvar
    public void cadastrarPessoa(Pessoa obj) {
        // Comando SQL (O ponto de interrogação é um espaço reservado)
        String sql = "INSERT INTO tabelaDAO (nome, idade) VALUES (?,?)";

        // Tenta conectar e preparar o comando
        try (Connection conn = Conexao.getConexao(); PreparedStatement pst = conn.prepareStatement(sql)) {

            // Preenche o primeiro '?' com o nome que está dentro do objeto 'obj'
            pst.setString(1, obj.getNome());
            pst.setInt(2,obj.getIdade());

            // Executa o comando no banco de dados
            pst.execute();

            // Mensagem de sucesso para o usuário
            JOptionPane.showMessageDialog(null, "Nome e idade cadastrado com sucesso!");

        } catch (Exception e) {
            // Caso ocorra erro (ex: banco fora do ar), mostra o erro
            JOptionPane.showMessageDialog(null, "Erro no DAO: " + e.getMessage());
        }
    }
}
