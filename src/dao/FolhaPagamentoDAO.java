package dao;

import model.FolhaPagamento;
import conexao.Conexao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class FolhaPagamentoDAO {

    // INSERT
    public void inserir(FolhaPagamento f) {

        String sql = "INSERT INTO folha_pagamento (id_funcionario, salario_bruto, descontos, salario_liquido) VALUES (?, ?, ?, ?)";

        try (Connection conn = Conexao.conectar();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, f.getIdFuncionario());
            ps.setDouble(2, f.getSalarioBruto());
            ps.setDouble(3, f.getDescontos());
            ps.setDouble(4, f.getSalarioLiquido());

            ps.executeUpdate();
            System.out.println("Folha de pagamento cadastrada com sucesso!");

        } catch (SQLException e) {
            throw new RuntimeException("Erro ao inserir folha: " + e.getMessage());
        }
    }

    // SELECT com JOIN - Listar folhas
    public void listarFolha() {

        String sql = """
            SELECT 
                f.nome AS funcionario,
                c.nome AS cargo,
                d.nome AS departamento,
                fp.salario_bruto,
                fp.descontos,
                fp.salario_liquido,
                fp.data_pagamento
            FROM folha_pagamento fp
            JOIN funcionario f ON fp.id_funcionario = f.id_funcionario
            JOIN cargo c ON f.id_cargo = c.id_cargo
            JOIN departamento d ON f.id_departamento = d.id_departamento
            ORDER BY fp.data_pagamento DESC;
        """;

        try (Connection conn = Conexao.conectar();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            System.out.println("\n--- FOLHA DE PAGAMENTO ---");

            while (rs.next()) {
                System.out.println("Funcionário: " + rs.getString("funcionario"));
                System.out.println("Cargo: " + rs.getString("cargo"));
                System.out.println("Departamento: " + rs.getString("departamento"));
                System.out.println("Salário bruto: " + rs.getDouble("salario_bruto"));
                System.out.println("Descontos: " + rs.getDouble("descontos"));
                System.out.println("Salário líquido: " + rs.getDouble("salario_liquido"));
                System.out.println("Data: " + rs.getDate("data_pagamento"));
                System.out.println("----------------------------");
            }

        } catch (SQLException e) {
            throw new RuntimeException("Erro ao listar folha: " + e.getMessage());
        }
    }

    // GROUP BY - Total da folha por departamento
    public void totalPorDepartamento() {

        String sql = """
            SELECT 
                d.nome AS departamento,
                SUM(fp.salario_liquido) AS total_folha
            FROM folha_pagamento fp
            JOIN funcionario f ON fp.id_funcionario = f.id_funcionario
            JOIN departamento d ON f.id_departamento = d.id_departamento
            GROUP BY d.nome
            ORDER BY total_folha DESC;
        """;

        try (Connection conn = Conexao.conectar();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            System.out.println("\n--- TOTAL DA FOLHA POR DEPARTAMENTO ---");

            while (rs.next()) {
                System.out.printf("Departamento: %-15s | Total: R$ %.2f%n",
                        rs.getString("departamento"),
                        rs.getDouble("total_folha"));
            }

        } catch (SQLException e) {
            throw new RuntimeException("Erro no relatório: " + e.getMessage());
        }
    }
}
