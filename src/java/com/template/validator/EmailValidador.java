package com.template.validator;

import com.template.model.AlunosDTO;
import java.util.regex.Pattern;

public class EmailValidador implements Validador<AlunosDTO> {
    private static final Pattern EMAIL_PATTERN = Pattern.compile("^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$");

    public EmailValidador() {
    }

    @Override
    public void validar(AlunosDTO aluno) throws IllegalArgumentException {
        String email = (aluno != null) ? aluno.getEmail() : null;

        if (email == null || email.trim().isEmpty()) {
            throw new IllegalArgumentException("O campo E-mail é obrigatório.");
        }

        if (!EMAIL_PATTERN.matcher(email).matches()) {
            throw new IllegalArgumentException("Digite um e-mail válido (exemplo@dominio.com)!");
        }
    }
}