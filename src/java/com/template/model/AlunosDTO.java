package com.template.model;

public class AlunosDTO {
    private Integer id;
    private String nome;
    private String email;
    private String endereco;
    private String telefone;
    private String cidade;
    private String turno;

    public AlunosDTO() {}

    public AlunosDTO(Integer id, String nome, String email, String endereco, String telefone, String cidade, String turno) {
        this.id = id;
        this.nome = nome;
        this.email = email;
        this.endereco = endereco;
        this.telefone = telefone;
        this.cidade = cidade;
        this.turno = turno;
    }

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getEndereco() { return endereco; }
    public void setEndereco(String endereco) { this.endereco = endereco; }

    public String getTelefone() { return telefone; }
    public void setTelefone(String telefone) { this.telefone = telefone; }

    public String getCidade() { return cidade; }
    public void setCidade(String cidade) { this.cidade = cidade; }

    public String getTurno() { return turno; }
    public void setTurno(String turno) { this.turno = turno; }
}