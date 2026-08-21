package com.template.dao;

import com.template.model.AlunosDTO;
import com.template.util.Conexao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AlunosDAO {

    public List<AlunosDTO> listarAlunos() throws SQLException {
        List<AlunosDTO> lista = new ArrayList<>();
        String sql = "SELECT * FROM alunos ORDER BY id DESC";

        try (Connection conn = Conexao.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                AlunosDTO aluno = new AlunosDTO();
                aluno.setId(rs.getInt("id"));
                aluno.setNome(rs.getString("nome"));
                aluno.setEmail(rs.getString("email"));

                try { aluno.setEndereco(rs.getString("endereco")); } catch (Exception ignored) {}
                try { aluno.setTelefone(rs.getString("telefone")); } catch (Exception ignored) {}
                try { aluno.setCidade(rs.getString("cidade")); } catch (Exception ignored) {}
                try { aluno.setTurno(rs.getString("turno")); } catch (Exception ignored) {}

                lista.add(aluno);
            }
        }
        return lista;
    }

    public List<AlunosDTO> listarTodos() throws SQLException {
        return listarAlunos();
    }

    public void cadastrarAluno(AlunosDTO aluno) throws SQLException {
        String sql = "INSERT INTO alunos (nome, email, endereco, telefone, cidade, turno) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection conn = Conexao.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, aluno.getNome());
            stmt.setString(2, aluno.getEmail());
            stmt.setString(3, aluno.getEndereco());
            stmt.setString(4, aluno.getTelefone());
            stmt.setString(5, aluno.getCidade());
            stmt.setString(6, aluno.getTurno());
            stmt.executeUpdate();
        }
    }

    public void alterarAluno(AlunosDTO aluno) throws SQLException {
        String sql = "UPDATE alunos SET nome=?, email=?, endereco=?, telefone=?, cidade=?, turno=? WHERE id=?";
        try (Connection conn = Conexao.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, aluno.getNome());
            stmt.setString(2, aluno.getEmail());
            stmt.setString(3, aluno.getEndereco());
            stmt.setString(4, aluno.getTelefone());
            stmt.setString(5, aluno.getCidade());
            stmt.setString(6, aluno.getTurno());
            stmt.setInt(7, aluno.getId());
            stmt.executeUpdate();
        }
    }

    public void excluirAluno(int id) throws SQLException {
        String sql = "DELETE FROM alunos WHERE id=?";
        try (Connection conn = Conexao.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            stmt.executeUpdate();
        }
    }

    public void salvar(AlunosDTO aluno) throws SQLException {
        if (aluno.getId() == null || aluno.getId() == 0) {
            cadastrarAluno(aluno);
        } else {
            alterarAluno(aluno);
        }
    }

    public void excluir(int id) throws SQLException {
        excluirAluno(id);
    }
}