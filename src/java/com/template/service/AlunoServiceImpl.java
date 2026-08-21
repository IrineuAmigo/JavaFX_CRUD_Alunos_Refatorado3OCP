package com.template.service;

import com.template.dao.AlunosDAO;
import com.template.model.AlunosDTO;
import com.template.validator.AlunoValidatorComposite;

import java.sql.SQLException;
import java.util.List;

public class AlunoServiceImpl implements AlunoService {

    private final AlunosDAO alunosDAO = new AlunosDAO();
    private final AlunoValidatorComposite validador = new AlunoValidatorComposite();

    @Override
    public void salvar(AlunosDTO aluno) throws SQLException {
        // Valida os campos (lança IllegalArgumentException se houver erro de validação)
        validador.validar(aluno);

        // Se tiver ID válido realiza o UPDATE, caso contrário faz o INSERT
        if (aluno.getId() != null && aluno.getId() > 0) {
            alunosDAO.alterarAluno(aluno);
        } else {
            alunosDAO.cadastrarAluno(aluno);
        }
    }

    @Override
    public void atualizar(AlunosDTO aluno) throws SQLException {
        salvar(aluno);
    }

    @Override
    public void excluir(int id) throws SQLException {
        alunosDAO.excluirAluno(id);
    }

    @Override
    public List<AlunosDTO> listarTodos() throws SQLException {
        return alunosDAO.listarAlunos();
    }
}
