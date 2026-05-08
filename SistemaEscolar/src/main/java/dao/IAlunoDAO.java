package dao;

import model.Aluno;

import java.util.List;
import java.util.Optional;

public interface IAlunoDAO {
    // CRUD
    // C -> CREATE
    void salvarAluno(Aluno aluno);
    // R -> READ
    List<Aluno>listarTodosAlunos();
    // U -> UPDATE
    void atualizarAluno(Aluno aluno);
    // D -> DELETE
    void excluirAluno(int id);

    // Get by ID
    Optional<Aluno> buscarPorId(int id);
}