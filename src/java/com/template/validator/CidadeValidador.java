package com.template.validator;

import com.template.model.AlunosDTO;

public class CidadeValidador implements Validador<AlunosDTO> {
    @Override
    public void validar(AlunosDTO aluno) throws IllegalArgumentException {
        if (aluno.getCidade() == null || aluno.getCidade().trim().isEmpty()) {
            throw new IllegalArgumentException("O campo 'Cidade' é obrigatório.");
        }
    }
}
