package daoImplements;

import dao.IAlunoDAO;
import model.Aluno;

import java.util.List;

public class AlunoDAOImplements implements IAlunoDAO {
    @Override
    public void salvarAluno(Aluno aluno) {
    }

    @Override
    public List<Aluno> listarTodosAlunos() {
        return List.of();
    }

    @Override
    public void atualizarAluno(Aluno aluno) {

    }

    @Override
    public void excluirAluno(int id) {

    }
}
