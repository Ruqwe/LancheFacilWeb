package br.com.lanchefacil.service;

import br.com.lanchefacil.model.Cliente;
import br.com.lanchefacil.repository.Repository;
import java.util.List;

public class ClienteService {
    private final Repository<Cliente> clientes;

    public ClienteService(Repository<Cliente> clientes) { this.clientes = clientes; }
    public List<Cliente> listar() { return clientes.listar(); }
    public Cliente cadastrar(String nome, String telefone) { return clientes.salvar(new Cliente(0, nome, telefone)); }
    public Cliente atualizar(int id, String nome, String telefone) {
        if (clientes.buscar(id).isEmpty()) throw new IllegalArgumentException("Cliente não encontrado");
        return clientes.salvar(new Cliente(id, nome, telefone));
    }
    public void excluir(int id) { clientes.excluir(id); }
}
