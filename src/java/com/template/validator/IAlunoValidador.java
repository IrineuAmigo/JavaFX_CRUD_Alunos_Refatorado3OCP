package com.template.validator;

import com.template.model.AlunosDTO;

public interface IAlunoValidador {
    void validar(AlunosDTO aluno) throws IllegalArgumentException;
}