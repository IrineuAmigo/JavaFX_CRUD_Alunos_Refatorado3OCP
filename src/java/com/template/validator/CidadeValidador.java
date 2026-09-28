package com.template.validator;

public class CidadeValidador implements validator.Validador<String> {

    private final String cidade;

    public CidadeValidador(String cidade) {
        this.cidade = cidade;
    }

    @Override
    public boolean validar(String cidade) throws IllegalArgumentException {
        return cidade != null && !cidade.trim().isEmpty();
    }

    @Override
    public String getMensagemErro() {
        return "O campo 'Cidade' é obrigatório.";
    }

    @Override
    public String getValor() {
        return cidade;
    }
}