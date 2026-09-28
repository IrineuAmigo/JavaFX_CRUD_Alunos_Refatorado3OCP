package com.template.validator;

import java.util.regex.Pattern;

public class EmailValidador implements validator.Validador<String> {

    private static final Pattern EMAIL_PATTERN = Pattern.compile("^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$");
    private final String email;

    public EmailValidador(String email) {
        this.email = email;
    }

    @Override
    public boolean validar(String email) throws IllegalArgumentException {
        if (email == null || email.trim().isEmpty()) {
            return false;
        }
        return EMAIL_PATTERN.matcher(email).matches();
    }

    @Override
    public String getMensagemErro() {
        return "Digite um e-mail válido (exemplo@dominio.com)!";
    }

    @Override
    public String getValor() {
        return email;
    }
}