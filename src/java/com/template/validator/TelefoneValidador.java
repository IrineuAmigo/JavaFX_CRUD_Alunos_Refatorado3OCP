package com.template.validator;

import com.template.model.AlunosDTO;

public class TelefoneValidador implements Validador<AlunosDTO> {

    @Override
    public void validar(AlunosDTO aluno) throws IllegalArgumentException {
        String telefone = aluno.getTelefone();

        if (telefone == null || telefone.trim().isEmpty()) {
            throw new IllegalArgumentException("O campo Telefone é obrigatório.");
        }

        // Remove parênteses, traços, pontos e espaços
        String apenasNumeros = telefone.replaceAll("\\D", "");

        // Valida DDD (11-99) + Fixo (10 dígitos) ou Celular (11 dígitos)
        boolean ehValido = apenasNumeros.matches("^[1-9]{2}(?:[2-5]\\d{7}|9\\d{8})$");

        if (!ehValido) {
            throw new IllegalArgumentException(
                    "Telefone inválido! Informe um número válido com DDD. " +
                            "Exemplos: (14) 99999-8888 ou (14) 3333-4444."
            );
        }
    }
}