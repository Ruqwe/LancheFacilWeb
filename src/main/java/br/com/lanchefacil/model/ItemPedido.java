package br.com.lanchefacil.model;

import java.math.BigDecimal;

public record ItemPedido(Produto produto, int quantidade) {
    public ItemPedido {
        if (produto == null) throw new IllegalArgumentException("Produto é obrigatório");
        if (quantidade <= 0) throw new IllegalArgumentException("Quantidade deve ser maior que zero");
    }
    public BigDecimal subtotal() { return produto.preco().multiply(BigDecimal.valueOf(quantidade)); }
}
