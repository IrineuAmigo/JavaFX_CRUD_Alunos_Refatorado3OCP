package com.template.validator;

public class NomeValidador implements validator.Validador<String> {

    private final String nome;

    public NomeValidador(String nome) {
        this.nome = nome;
    }

    @Override
    public boolean validar(String nome) throws IllegalArgumentException {
        return nome != null && nome.trim().length() >= 2;
    }

    @Override
    public String getMensagemErro() {
        return "O campo 'Nome' deve ter pelo menos 2 caracteres.";
    }

    @Override
    public String getValor() {
        return nome;
    }
}