package com.template.validator;

import com.template.model.AlunosDTO;
import java.util.ArrayList;
import java.util.List;

/**
 * Classe responsável por reunir e executar todas as validações de Aluno.
 * Implementa a interface IAlunoValidador e executa as validações com foreach.
 */
public class AlunoValidatorComposite implements IAlunoValidador {

    @Override
    public void validar(AlunosDTO aluno) throws IllegalArgumentException {
        if (aluno == null) {
            throw new IllegalArgumentException("O objeto Aluno não pode ser nulo.");
        }

        List<validator.Validador<String>> validadores = new ArrayList<>();

        validadores.add(new NomeValidador(aluno.getNome()));
        validadores.add(new EmailValidador(aluno.getEmail()));
        validadores.add(new TelefoneValidador(aluno.getTelefone()));
        validadores.add(new CidadeValidador(aluno.getCidade()));

        for (validator.Validador<String> validador : validadores) {
            if (!validador.validar(validador.getValor())) {
                throw new IllegalArgumentException(validador.getMensagemErro());
            }
        }
    }
}