package com.template.service;

import com.template.dao.AlunosDAO;
import com.template.model.AlunosDTO;
import com.template.validator.IAlunoValidador;

import java.sql.SQLException;
import java.util.List;

public class AlunoServiceImpl implements AlunoService {

    private final AlunosDAO alunosDAO;
    private final IAlunoValidador validador;

    // Injeção de Dependência via Construtor (DIP)
    public AlunoServiceImpl(AlunosDAO alunosDAO, IAlunoValidador validador) {
        this.alunosDAO = alunosDAO;
        this.validador = validador;
    }

    @Override
    public void salvar(AlunosDTO aluno) throws SQLException {
        // Validação executada antes de salvar ou atualizar
        validador.validar(aluno);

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
