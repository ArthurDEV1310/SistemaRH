package main;

import dao.FuncionarioDAO;
import dao.FolhaPagamentoDAO;
import model.Funcionario;
import model.FolhaPagamento;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        FuncionarioDAO dao = new FuncionarioDAO();
        FolhaPagamentoDAO folhaDAO = new FolhaPagamentoDAO();

        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n--- SISTEMA RH ---");
            System.out.println("1 - Cadastrar funcionário");
            System.out.println("2 - Listar funcionários");
            System.out.println("3 - Atualizar email");
            System.out.println("4 - Atualizar idade e telefone");
            System.out.println("5 - Remover funcionário");
            System.out.println("6 - Lançar folha de pagamento");
            System.out.println("7 - Ver folha de pagamento");
            System.out.println("8 - Total da folha por departamento");
            System.out.println("0 - Sair");

            int op = sc.nextInt();
            sc.nextLine();

            if (op == 1) {

                System.out.print("Nome: ");
                String nome = sc.nextLine();

                System.out.print("CPF: ");
                String cpf = sc.nextLine();

                System.out.print("Email: ");
                String email = sc.nextLine();

                System.out.print("ID Cargo: ");
                int cargo = sc.nextInt();

                System.out.print("ID Departamento: ");
                int depto = sc.nextInt();

                System.out.print("Idade: ");
                int idade = sc.nextInt();
                sc.nextLine();

                System.out.print("Telefone: ");
                String telefone = sc.nextLine();

                dao.inserir(new Funcionario(nome, cpf, email, cargo, depto, idade, telefone));

                System.out.println("Funcionário cadastrado!");

            } else if (op == 2) {

                dao.listar().forEach(System.out::println);

            } else if (op == 3) {

                System.out.print("ID funcionário: ");
                int id = sc.nextInt();
                sc.nextLine();

                System.out.print("Novo email: ");
                String novoEmail = sc.nextLine();

                dao.atualizarEmail(id, novoEmail);
                System.out.println("Email atualizado!");

            } else if (op == 4) {

                System.out.print("ID funcionário: ");
                int id = sc.nextInt();

                System.out.print("Nova idade: ");
                int idade = sc.nextInt();
                sc.nextLine();

                System.out.print("Novo telefone: ");
                String telefone = sc.nextLine();

                dao.atualizarDados(id, idade, telefone);
                System.out.println("Dados atualizados!");

            } else if (op == 5) {

                System.out.print("ID funcionário: ");
                int id = sc.nextInt();

                dao.deletar(id);
                System.out.println("Funcionário removido!");

            } else if (op == 6) {

                System.out.print("ID do funcionário: ");
                int idFunc = sc.nextInt();

                System.out.print("Salário bruto: ");
                double bruto = sc.nextDouble();

                System.out.print("Descontos: ");
                double desc = sc.nextDouble();

                double liquido = bruto - desc;

                FolhaPagamento f = new FolhaPagamento();
                f.setIdFuncionario(idFunc);
                f.setSalarioBruto(bruto);
                f.setDescontos(desc);
                f.setSalarioLiquido(liquido);

                folhaDAO.inserir(f);

            } else if (op == 7) {

                folhaDAO.listarFolha();

            } else if (op == 8) {

                folhaDAO.totalPorDepartamento();

            } else if (op == 0) {

                break;

            } else {

                System.out.println("Opção inválida!");

            }
        }

        sc.close();
    }
}
