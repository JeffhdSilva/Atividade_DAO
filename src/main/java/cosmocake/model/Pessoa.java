package cosmocake.model;

/**
 *
 * @author Aluno
 */
public class Pessoa {

    // Atributos que espelham as colunas do banco de dados
    private int id;
    private String nome;
    private int idade;

    // Criar os métodos Getter e Setter: Necessários para o DAO ler os dados do objeto
    // alt+insert

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }
    
    
}
