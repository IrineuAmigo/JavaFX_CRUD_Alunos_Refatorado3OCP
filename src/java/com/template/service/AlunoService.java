package com.template.service;

import com.template.model.AlunosDTO;
import java.sql.SQLException;
import java.util.List;

public interface AlunoService {
    void salvar(AlunosDTO aluno) throws SQLException, IllegalArgumentException;
    void atualizar(AlunosDTO aluno) throws SQLException, IllegalArgumentException;
    void excluir(int id) throws SQLException;
    List<AlunosDTO> listarTodos() throws SQLException;
}
