package com.template.validator;

import com.template.model.AlunosDTO;
import java.util.regex.Pattern;

public class EmailValidador implements Validador<AlunosDTO> {
    private static final Pattern EMAIL_PATTERN = 
            Pattern.compile("^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,6}$");

    @Override
    public void validar(AlunosDTO aluno) throws IllegalArgumentException {
        if (aluno.getEmail() == null || aluno.getEmail().trim().isEmpty()) {
            throw new IllegalArgumentException("O campo 'E-mail' é obrigatório.");
        }
        if (!EMAIL_PATTERN.matcher(aluno.getEmail().trim()).matches()) {
            throw new IllegalArgumentException("Forneça um e-mail válido (exemplo: usuario@dominio.com).");
        }
    }
}
