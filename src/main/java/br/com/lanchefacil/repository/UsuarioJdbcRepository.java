package br.com.lanchefacil.repository;

import br.com.lanchefacil.model.Usuario;
import java.sql.*;
import java.util.Optional;

public class UsuarioJdbcRepository implements UsuarioRepository {
    public Optional<Usuario> buscarPorCredenciais(String login, String senha) {
        String sql = "SELECT * FROM Usuarios WHERE login = ? AND senha = ?";
        try (Connection c = ConnectionFactory.abrir(); PreparedStatement s = c.prepareStatement(sql)) {
            s.setString(1, login);
            s.setString(2, senha);
            try (ResultSet rs = s.executeQuery()) {
                return rs.next() ? Optional.of(new Usuario(rs.getInt("id_usuario"), rs.getString("nome"),
                        rs.getString("login"), rs.getString("tipo_usuario"))) : Optional.empty();
            }
        } catch (SQLException e) {
            throw new IllegalStateException("Erro ao autenticar", e);
        }
    }
}
