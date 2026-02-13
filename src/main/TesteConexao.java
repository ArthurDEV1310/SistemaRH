package main;

import conexao.Conexao;

public class TesteConexao {
    public static void main(String[] args) {

        try {
            Conexao.conectar();
            System.out.println("Conectado com sucesso!");
        } catch (Exception e) {
            System.out.println("Erro: " + e.getMessage());
        }

    }
}
