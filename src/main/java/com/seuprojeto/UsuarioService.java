package com.seuprojeto;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

public class UsuarioService {

    // ==========================================
    // CADASTRAR
    // ==========================================

    public void cadastrar(String nome, String email) {

        String sql = "INSERT INTO usuarios (nome, email) VALUES (?, ?)";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, nome);
            stmt.setString(2, email);

            stmt.executeUpdate();

            System.out.println("\n✅ Usuário cadastrado com sucesso!");

        } catch (Exception e) {

            System.out.println(
                    "\n❌ Erro ao cadastrar: " + e.getMessage()
            );
        }
    }


    // ==========================================
    // LISTAR TODOS
    // ==========================================

    public void listar() {

        String sql = "SELECT * FROM usuarios ORDER BY id";

        try (Connection conn = Conexao.conectar();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            System.out.println("\n========== USUÁRIOS ==========");

            boolean encontrou = false;

            while (rs.next()) {

                encontrou = true;

                int id = rs.getInt("id");
                String nome = rs.getString("nome");
                String email = rs.getString("email");

                System.out.println("ID: " + id);
                System.out.println("Nome: " + nome);
                System.out.println("Email: " + email);
                System.out.println("------------------------------");
            }

            if (!encontrou) {
                System.out.println("Nenhum usuário cadastrado.");
            }

        } catch (Exception e) {

            System.out.println(
                    "\n❌ Erro ao listar usuários: "
                            + e.getMessage()
            );
        }
    }


    // ==========================================
    // BUSCAR POR ID
    // ==========================================

    public void buscarPorId(int id) {

        String sql = "SELECT * FROM usuarios WHERE id = ?";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);

            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {

                System.out.println("\n===== USUÁRIO ENCONTRADO =====");
                System.out.println("ID: " + rs.getInt("id"));
                System.out.println("Nome: " + rs.getString("nome"));
                System.out.println("Email: " + rs.getString("email"));

            } else {

                System.out.println(
                        "\n❌ Usuário não encontrado."
                );
            }

        } catch (Exception e) {

            System.out.println(
                    "\n❌ Erro ao buscar usuário: "
                            + e.getMessage()
            );
        }
    }


    // ==========================================
    // EDITAR
    // ==========================================

    public void editar(int id, String nome, String email) {

        String sql =
                "UPDATE usuarios SET nome = ?, email = ? WHERE id = ?";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, nome);
            stmt.setString(2, email);
            stmt.setInt(3, id);

            int linhasAlteradas = stmt.executeUpdate();

            if (linhasAlteradas > 0) {

                System.out.println(
                        "\n✅ Usuário atualizado com sucesso!"
                );

            } else {

                System.out.println(
                        "\n❌ Usuário não encontrado."
                );
            }

        } catch (Exception e) {

            System.out.println(
                    "\n❌ Erro ao editar usuário: "
                            + e.getMessage()
            );
        }
    }


    // ==========================================
    // REMOVER
    // ==========================================

    public void remover(int id) {

        String sql = "DELETE FROM usuarios WHERE id = ?";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);

            int linhasAlteradas = stmt.executeUpdate();

            if (linhasAlteradas > 0) {

                System.out.println(
                        "\n✅ Usuário removido com sucesso!"
                );

            } else {

                System.out.println(
                        "\n❌ Usuário não encontrado."
                );
            }

        } catch (Exception e) {

            System.out.println(
                    "\n❌ Erro ao remover usuário: "
                            + e.getMessage()
            );
        }
    }
}