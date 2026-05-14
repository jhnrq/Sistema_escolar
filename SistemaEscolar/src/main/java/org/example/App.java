package org.example;
import daoImplements.AlunoDAOImplements;
import daoImplements.TurmaDAOImplements;
import database.sqlConn;
import model.Aluno;
import model.Turma;

import java.sql.SQLOutput;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args ) {
        sqlConn.testConnection();

        AlunoDAOImplements alunoDaoMethods = new AlunoDAOImplements();
        TurmaDAOImplements turmaDAOImplements = new TurmaDAOImplements();

        Scanner sc = new Scanner(System.in);

        int opcao;

        do {
            System.out.println("===== MENU =====");
            System.out.println("1. Inserir aluno");
            System.out.println("2. Atualizar aluno");
            System.out.println("3. Excluir aluno");
            System.out.println("4. Listar aluno");
            System.out.println("5. Pesquisar aluno por ID");
            System.out.println("6. Listar turmas e alunos");
            System.out.println("0. Sair");

            System.out.print("Opção desejada: ");
            opcao = sc.nextInt();
            sc.nextLine();

            switch (opcao){
                case 1:
                    System.out.println("==== CADASTRAR ALUNO ====");
                    System.out.print("Nome: ");
                    String nome = sc.nextLine();

                    System.out.print("CPF: ");
                    String cpf = sc.nextLine();

                    System.out.print("Email: ");
                    String email = sc.nextLine();

                    System.out.print("Data de Nascimento: ");
                    LocalDate dataNasc;
                    try{
                        dataNasc = LocalDate.parse(sc.nextLine());
                    }catch (Exception e){
                        throw new RuntimeException("Erro. Tente: aaaa-mm-dd " + e);
                    }

                    System.out.print("Telefone: ");
                    String telefone = sc.nextLine();

                    Aluno alunoNovo = new Aluno(nome, cpf, email, dataNasc, telefone);
                    alunoDaoMethods.salvarAluno(alunoNovo);
                    break;
                case 2:
                    System.out.println("==== ATUALIZAR ALUNO ====");
                    for(Aluno listaAluno : alunoDaoMethods.listarTodosAlunos()){
                        System.out.println(listaAluno);
                    }
                    System.out.print("Informe o ID para atualizar o aluno: ");
                    int alunoId = sc.nextInt();

                    Optional<Aluno>alunoEncontrado = alunoDaoMethods.buscarPorId(alunoId);
                    if(alunoEncontrado.isPresent()){
                        System.out.println("Novo nome: ");
                        String newName = sc.nextLine();
                        alunoEncontrado.get().setNome(newName);

                        System.out.print("Novo email: ");
                        String newEmail = sc.nextLine();
                        alunoEncontrado.get().setEmail(newEmail);

                        System.out.print("Novo telefone: ");
                        String newTelefone = sc.nextLine();
                        alunoEncontrado.get().setTelefone(newTelefone);
                        
                        System.out.println("Atualizado com sucesso!");
                    }
                    break;
                case 3:
                    System.out.println("==== EXCLUIR ALUNO ====");
                    for(Aluno listaAluno : alunoDaoMethods.listarTodosAlunos()){
                        System.out.println(listaAluno);
                    }

                    System.out.print("Digite o ID para excluir: ");
                    int id = sc.nextInt();
                    alunoDaoMethods.excluirAluno(id);

                    break;
                case 4:
                    System.out.println("==== LISTAR ALUNO ====");
                    List<Aluno> todosAlunos = alunoDaoMethods.listarTodosAlunos();

                    if (todosAlunos.isEmpty()){
                        System.out.println("Nenhum aluno encontrado.");
                    } else {
                        for (Aluno aluno : todosAlunos){
                            System.out.println(aluno);
                        }
                    }
                    break;
                case 5:
                    System.out.println("==== LISTAR POR ID ====");
                    System.out.print("Informe um ID para buscar: ");
                    int idBusca = sc.nextInt();

                    Optional<Aluno> alunoEncontrado2 = alunoDaoMethods.buscarPorId(idBusca);
                    if (alunoEncontrado2.isPresent()){
                        System.out.println(alunoEncontrado2);
                    } else{
                        System.out.println("Nenhum aluno encontrado.");
                    }
                    break;
                case 6:
                    System.out.println("==== LISTAR TURMAS ====");

                    List<Turma> todasTurmas = turmaDAOImplements.listarTodasTurmas();

                    if(todasTurmas.isEmpty()){
                        System.out.println("Nenhuma turma encontrada.");
                    } else{
                        for(Turma turma : todasTurmas){
                            System.out.println(turma);
                        }
                    }

                    System.out.println("Informe o ID da turma para visualizar os alunos: ");
                    int idInformado = sc.nextInt();

                    List<Aluno> alunosTurmaEncontrada = turmaDAOImplements.listarAlunosPorTurmaID(idInformado);
                    if(alunosTurmaEncontrada.isEmpty()){
                        System.out.println("Nenhum aluno encontrado");
                    } else{
                        System.out.println("Alunos encontrados: ");
                        for(Aluno aluno : alunosTurmaEncontrada){
                            System.out.println(aluno);
                        }
                    }
                    
                    break;
            }

        } while (opcao != 0);


    }
}
