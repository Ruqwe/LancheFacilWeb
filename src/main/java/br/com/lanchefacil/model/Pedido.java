package br.com.lanchefacil.model;

import java.math.BigDecimal;
import java.util.List;

public record Pedido(List<ItemPedido> itens) {
    public Pedido { itens = List.copyOf(itens); }
    public BigDecimal total() {
        return itens.stream().map(ItemPedido::subtotal).reduce(BigDecimal.ZERO, BigDecimal::add);
    }
}
