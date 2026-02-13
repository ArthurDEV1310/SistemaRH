package model;

public class Funcionario {

    private int id;
    private String nome;
    private String cpf;
    private String email;
    private int idCargo;
    private int idDepartamento;
    private int idade;
    private String telefone;

    // Construtor completo
    public Funcionario(String nome, String cpf, String email, int idCargo, int idDepartamento, int idade, String telefone) {
        this.nome = nome;
        this.cpf = cpf;
        this.email = email;
        this.idCargo = idCargo;
        this.idDepartamento = idDepartamento;
        this.idade = idade;
        this.telefone = telefone;
    }

    public Funcionario() {}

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

    public String getCpf() { 
        return cpf; 
    }

    public void setCpf(String cpf) { 
        this.cpf = cpf; 
    }

    public String getEmail() { 
        return email; 
    }

    public void setEmail(String email) { 
        this.email = email; 
    }

    public int getIdCargo() { 
        return idCargo; 
    }

    public void setIdCargo(int idCargo) { 
        this.idCargo = idCargo; 
    }

    public int getIdDepartamento() { 
        return idDepartamento; 
    }

    public void setIdDepartamento(int idDepartamento) { 
        this.idDepartamento = idDepartamento; 
    }

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }
}
