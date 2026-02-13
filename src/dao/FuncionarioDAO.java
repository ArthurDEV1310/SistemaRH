package dao;

import conexao.Conexao;
import model.Funcionario;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class FuncionarioDAO {

    public void inserir(Funcionario f) {

        String sql = """
            INSERT INTO funcionario 
            (nome, cpf, email, id_cargo, id_departamento, idade, telefone) 
            VALUES (?, ?, ?, ?, ?, ?, ?)
        """;

        try (Connection con = Conexao.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, f.getNome());
            ps.setString(2, f.getCpf());
            ps.setString(3, f.getEmail());
            ps.setInt(4, f.getIdCargo());
            ps.setInt(5, f.getIdDepartamento());
            ps.setInt(6, f.getIdade());
            ps.setString(7, f.getTelefone());

            ps.execute();

        } catch (SQLException e) {
            throw new RuntimeException("Erro ao inserir: " + e.getMessage());
        }
    }

    public List<String> listar() {

        String sql = """
            SELECT 
                f.id_funcionario,
                f.nome,
                f.idade,
                f.telefone,
                c.nome AS cargo,
                d.nome AS departamento
            FROM funcionario f
            JOIN cargo c ON f.id_cargo = c.id_cargo
            JOIN departamento d ON f.id_departamento = d.id_departamento
            ORDER BY f.id_funcionario;
        """;

        List<String> lista = new ArrayList<>();

        try (Connection con = Conexao.conectar();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                lista.add(
                        rs.getInt("id_funcionario") + " | " +
                        rs.getString("nome") + " | " +
                        rs.getInt("idade") + " | " +
                        rs.getString("telefone") + " | " +
                        rs.getString("cargo") + " | " +
                        rs.getString("departamento")
                );
            }

        } catch (SQLException e) {
            throw new RuntimeException("Erro ao listar: " + e.getMessage());
        }

        return lista;
    }

    public void atualizarEmail(int id, String email) {

        String sql = "UPDATE funcionario SET email = ? WHERE id_funcionario = ?";

        try (Connection con = Conexao.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, email);
            ps.setInt(2, id);
            ps.execute();

        } catch (SQLException e) {
            throw new RuntimeException("Erro ao atualizar email: " + e.getMessage());
        }
    }

    public void atualizarDados(int id, int idade, String telefone) {

        String sql = "UPDATE funcionario SET idade = ?, telefone = ? WHERE id_funcionario = ?";

        try (Connection con = Conexao.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, idade);
            ps.setString(2, telefone);
            ps.setInt(3, id);
            ps.execute();

        } catch (SQLException e) {
            throw new RuntimeException("Erro ao atualizar dados: " + e.getMessage());
        }
    }

    public void deletar(int id) {

        String sql = "DELETE FROM funcionario WHERE id_funcionario = ?";

        try (Connection con = Conexao.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.execute();

        } catch (SQLException e) {
            throw new RuntimeException("Erro ao deletar: " + e.getMessage());
        }
    }
}
