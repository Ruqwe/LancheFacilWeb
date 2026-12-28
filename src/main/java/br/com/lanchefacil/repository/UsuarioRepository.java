package br.com.lanchefacil.repository;

import br.com.lanchefacil.model.Usuario;
import java.util.Optional;

public interface UsuarioRepository {
    Optional<Usuario> buscarPorCredenciais(String login, String senha);
}
