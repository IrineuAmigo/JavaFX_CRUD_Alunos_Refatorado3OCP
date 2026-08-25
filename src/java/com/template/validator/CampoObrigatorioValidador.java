package com.template.validator;

public class CampoObrigatorioValidador implements Validador<String> {

    private final String nomeCampo;

    public CampoObrigatorioValidador(String nomeCampo) {
        this.nomeCampo = nomeCampo;
    }

    @Override
    public void validar(String valor) throws IllegalArgumentException {
        if (valor == null || valor.trim().isEmpty()) {
            throw new IllegalArgumentException("O campo " + nomeCampo + " deve ser preenchido.");
        }
    }
}