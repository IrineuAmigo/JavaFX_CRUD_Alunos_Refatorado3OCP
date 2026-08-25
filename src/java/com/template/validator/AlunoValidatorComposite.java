package com.template.validator;

import com.template.model.AlunosDTO;
import java.util.ArrayList;
import java.util.List;

public class AlunoValidatorComposite implements Validador<AlunosDTO> {

    private final List<Validador<AlunosDTO>> validadores = new ArrayList<>();

    public AlunoValidatorComposite() {
        validadores.add(new NomeValidador());
        validadores.add(new TelefoneValidador());
        validadores.add(new CidadeValidador());
        validadores.add(new EmailValidador());
    }

    @Override
    public void validar(AlunosDTO aluno) throws IllegalArgumentException {
        if (aluno == null) {
            throw new IllegalArgumentException("Dados do aluno não foram informados.");
        }

        for (Validador<AlunosDTO> validador : validadores) {
            validador.validar(aluno);
        }
    }
}