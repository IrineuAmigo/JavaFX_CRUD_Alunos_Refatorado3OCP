package com.template.validator;

import com.template.model.AlunosDTO;
import java.util.ArrayList;
import java.util.List;

public class AlunoValidatorComposite implements Validador<AlunosDTO> {

    private final List<Validador<AlunosDTO>> validadores = new ArrayList<>();

    public AlunoValidatorComposite() {
        validadores.add(new NomeValidador());
        validadores.add(new EmailValidador());
        validadores.add(new TelefoneValidador());
        validadores.add(new CidadeValidador());
    }

    public void adicionarValidador(Validador<AlunosDTO> validador) {
        this.validadores.add(validador);
    }

    @Override
    public void validar(AlunosDTO aluno) throws IllegalArgumentException {
        for (Validador<AlunosDTO> validador : validadores) {
            validador.validar(aluno);
        }
    }
}