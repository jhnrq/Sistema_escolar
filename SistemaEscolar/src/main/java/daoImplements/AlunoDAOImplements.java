package daoImplements;
import com.mysql.cj.protocol.Resultset;
import dao.IAlunoDAO;
import database.sqlConn;
import model.Aluno;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class AlunoDAOImplements implements IAlunoDAO {
    @Override
    public void salvarAluno(Aluno aluno) {
        String sql = "INSERT INTO aluno (nome, cpf, email, data_nasc, telefone) VALUES (?, ?, ?, ?, ?)";

        try(Connection conn = sqlConn.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)){

            stmt.setString(1, aluno.getNome());
            stmt.setString(2, aluno.getCpf());
            stmt.setString(3, aluno.getEmail());
            stmt.setDate(4, Date.valueOf(aluno.getData_nasc()));
            stmt.setString(5, aluno.getTelefone());

            ResultSet chavepk = stmt.getGeneratedKeys();
            if(chavepk.next()) {
                aluno.setId(chavepk.getInt(1));
            }

            stmt.executeUpdate();
            System.out.println("Aluno cadastrado com sucesso!");

        } catch (SQLException e) {
            throw new RuntimeException("Erro ao cadastrar aluno." + e.getMessage());
        }
    }

    @Override
    public Optional<Aluno> buscarPorId(int id) {
        String sql = "SELECT * FROM aluno WHERE idAluno = ?";
        try(Connection conn = sqlConn.getConnection()) {
            PreparedStatement stmt = conn.prepareStatement(sql);

            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()){
                Aluno aluno = new Aluno(
                        rs.getInt("idAluno"),
                        rs.getString("nome"),
                        rs.getString("cpf"),
                        rs.getString("email"),
                        rs.getDate("data_nasc").toLocalDate(),
                        rs.getString("telefone"));
                return Optional.of(aluno);
            }

        } catch (SQLException e){
            System.out.println("Erro ao buscar aluno " + e.getMessage());
        }
        return Optional.empty();
    }

    @Override
    public List<Aluno> listarTodosAlunos() {
        String sql  = "SELECT * FROM aluno ORDER BY nome ASC";
        List<Aluno> alunos = new ArrayList<>();

        try (Connection conn = sqlConn.getConnection()){
            PreparedStatement stmt = conn.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()){
                alunos.add(new Aluno(
                        rs.getInt("idAluno"),
                        rs.getString("nome"),
                        rs.getString("cpf"),
                        rs.getString("email"),
                        rs.getDate("data_nasc").toLocalDate(),
                        rs.getString("telefone")));
            }

        } catch (SQLException e){
            System.err.println("Erro ao listar os alunos: " + e.getMessage());
        }

        return alunos;
    }

    @Override
    public void atualizarAluno(Aluno aluno) {
        String sql = "UPDATE aluno SET nome = ?, email = ?, telefone = ? WHERE idAluno = ?";
        try(Connection conn = sqlConn.getConnection()){
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, aluno.getNome());
            stmt.setString(2, aluno.getEmail());
            stmt.setString(3, aluno.getTelefone());
            stmt.setInt(4, aluno.getId());

            stmt.executeUpdate();
        } catch (SQLException e){
            System.err.println("Erro ao atualizar aluno " + e);
        }
    }

    @Override
    public void excluirAluno(int idAluno) {
        String sql = "DELETE FROM aluno WHERE idAluno = ?";
        try (Connection conn = sqlConn.getConnection()){
            PreparedStatement stmt = conn.prepareStatement(sql);

            stmt.setInt(1, idAluno);

            if (stmt.executeUpdate() == 0){
                System.out.println("Erro ao deletar aluno.");
            }
            stmt.executeUpdate();
            System.out.println("Aluno excluido com sucesso!");

        } catch (SQLException ex){
            System.err.println("Erro ao excluir aluno" + ex.getMessage());
        }

    }
}
