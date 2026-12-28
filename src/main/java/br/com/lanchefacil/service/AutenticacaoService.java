package br.com.lanchefacil.service;

import br.com.lanchefacil.model.Usuario;
import br.com.lanchefacil.repository.UsuarioRepository;
import java.util.Optional;

public class AutenticacaoService {
    private final UsuarioRepository usuarios;

    public AutenticacaoService(UsuarioRepository usuarios) { this.usuarios = usuarios; }
    public Optional<Usuario> autenticar(String login, String senha) {
        if (login == null || login.isBlank() || senha == null || senha.isEmpty()) return Optional.empty();
        return usuarios.buscarPorCredenciais(login.trim(), senha);
    }
}
