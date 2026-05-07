package model;
import java.time.LocalDate;

public class Aluno {
    private int id;
    private String nome;
    private String cpf;
    private String email;
    private LocalDate data_nasc;
    private String telefone;

    // Construtor para CRIAR um novo aluno
    public Aluno(String nome, String cpf, String email, LocalDate data_nasc, String telefone) {
        this.nome = nome;
        this.cpf = cpf;
        this.email = email;
        this.data_nasc = data_nasc;
        this.telefone = telefone;
    }

    // Construtor para LEITURA do banco (id ja existe)
    public Aluno(int id, String nome, String cpf, String email, LocalDate data_nasc, String telefone) {
        this.id = id;
        this.nome = nome;
        this.cpf = cpf;
        this.email = email;
        this.data_nasc = data_nasc;
        this.telefone = telefone;
    }

    public int getId() {return id;}

    public String getNome() {return nome;}

    public String getCpf() {return cpf;}

    public String getEmail() {return email;}

    public LocalDate getData_nasc() {return data_nasc;}

    public String getTelefone() {return telefone;}

    public void setId(int id) {this.id = id;}

    public void setNome(String nome) {this.nome = nome;}

    public void setCpf(String cpf) {this.cpf = cpf;}

    public void setEmail(String email) {this.email = email;}

    public void setData_nasc(LocalDate data_nasc) {this.data_nasc = data_nasc;}

    public void setTelefone(String telefone) {this.telefone = telefone;}

    @Override
    public String toString(){
        return String.format(
                "ALUNO: ID=%d - Nome:%s - CPF:%s - Email:%s - Nascimento:%s - Telefone:%s",
                id, nome, cpf, email, data_nasc, telefone
        );
    }
}
