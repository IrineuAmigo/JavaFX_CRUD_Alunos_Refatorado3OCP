package com.template.validator;

public class TelefoneValidador implements validator.Validador<String> {

    private final String telefone;

    public TelefoneValidador(String telefone) {
        this.telefone = telefone;
    }

    @Override
    public boolean validar(String telefone) throws IllegalArgumentException {
        if (telefone == null || telefone.trim().isEmpty()) {
            return false;
        }

        // Remove parênteses, traços, pontos e espaços
        String apenasNumeros = telefone.replaceAll("\\D", "");

        // Valida DDD (11-99) + Fixo (10 dígitos) ou Celular (11 dígitos)
        return apenasNumeros.matches("^[1-9]{2}(?:[2-5]\\d{7}|9\\d{8})$");
    }

    @Override
    public String getMensagemErro() {
        return "Telefone inválido! Informe um número válido com DDD. Exemplos: (14) 99999-8888 ou (14) 3333-4444.";
    }

    @Override
    public String getValor() {
        return telefone;
    }
}