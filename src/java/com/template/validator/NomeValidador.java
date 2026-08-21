package com.template.validator;

import com.template.model.AlunosDTO;

public class NomeValidador implements Validador<AlunosDTO> {
    @Override
    public void validar(AlunosDTO aluno) throws IllegalArgumentException {
        if (aluno.getNome() == null || aluno.getNome().trim().isEmpty()) {
            throw new IllegalArgumentException("O campo 'Nome' é obrigatório.");
        }
        if (aluno.getNome().trim().length() < 2) {
            throw new IllegalArgumentException("O campo 'Nome' deve ter pelo menos 2 caracteres.");
        }
    }
}
