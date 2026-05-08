package org.example;
import daoImplements.AlunoDAOImplements;
import database.sqlConn;
import model.Aluno;

import java.util.List;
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

        Scanner sc = new Scanner(System.in);

        int opcao;

        do {
            System.out.println("===== MENU =====");
            System.out.println("1. Inserir aluno");
            System.out.println("2. Atualizar aluno");
            System.out.println("3. Excluir aluno");
            System.out.println("4. Listar aluno");
            System.out.println("5. Pesquisar aluno por ID");
            System.out.println("0. Sair");

            opcao = sc.nextInt();
            sc.nextLine();

            switch (opcao){
                case 1:
                    System.out.println("==== CADASTRAR ALUNO ====");
                    break;
                case 2:
                    System.out.println("==== ATUALIZAR ALUNO ====");
                    break;
                case 3:
                    System.out.println("==== EXCLUIR ALUNO ====");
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

            }

        } while (opcao != 0);


    }
}
