package br.com.lanchefacil.model;

import java.math.BigDecimal;

public record Produto(int id, String nome, BigDecimal preco, Categoria categoria) implements Entidade<Produto> {
    public Produto {
        nome = Texto.obrigatorio(nome, "Nome");
        if (preco == null || preco.signum() <= 0) throw new IllegalArgumentException("Preço deve ser maior que zero");
    }
    public Produto comId(int novo) { return new Produto(novo, nome, preco, categoria); }
}
