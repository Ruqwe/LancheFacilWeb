package br.com.lanchefacil.service;

import br.com.lanchefacil.model.*;
import br.com.lanchefacil.repository.Repository;
import java.math.BigDecimal;
import java.util.List;

public class ProdutoService {
    private final Repository<Produto> produtos;
    private final Repository<Categoria> categorias;

    public ProdutoService(Repository<Produto> produtos, Repository<Categoria> categorias) {
        this.produtos = produtos;
        this.categorias = categorias;
    }
    public List<Produto> listar() { return produtos.listar(); }
    public Produto cadastrar(String nome, BigDecimal preco, int idCategoria) {
        return produtos.salvar(montar(0, nome, preco, idCategoria));
    }
    public Produto atualizar(int id, String nome, BigDecimal preco, int idCategoria) {
        if (produtos.buscar(id).isEmpty()) throw new IllegalArgumentException("Produto não encontrado");
        return produtos.salvar(montar(id, nome, preco, idCategoria));
    }
    public void excluir(int id) { produtos.excluir(id); }

    private Produto montar(int id, String nome, BigDecimal preco, int idCategoria) {
        Categoria categoria = categorias.buscar(idCategoria)
                .orElseThrow(() -> new IllegalArgumentException("Categoria não encontrada"));
        return new Produto(id, nome, preco, categoria);
    }
}
