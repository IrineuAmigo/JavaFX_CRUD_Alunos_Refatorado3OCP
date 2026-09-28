package com.template.validator;

import com.template.model.AlunosDTO;

/**
 * Validador para garantir o preenchimento dos campos obrigatórios (Requisito 2).
 */
public class CampoObrigatorioValidador implements validator.Validador<String> {
    private final String nomeCampo;
    private final String valor;

    public CampoObrigatorioValidador(String nomeCampo, String valor) {
        this.nomeCampo = nomeCampo;
        this.valor = valor;
    }
    @Override
    public boolean validar(String valorAtual) {
        return this.valor != null && !this.valor.trim().isEmpty();
    }

    @Override
    public String getMensagemErro() {
        return "O campo " + nomeCampo + " deve ser preenchido.";
    }
    @Override
    public String getValor() {
        return valor;
    }
}



