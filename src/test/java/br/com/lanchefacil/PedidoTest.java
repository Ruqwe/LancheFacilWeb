package br.com.lanchefacil;

import br.com.lanchefacil.model.*;
import java.math.BigDecimal;
import java.util.List;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PedidoTest {
    private final Produto burger = new Produto(1, "X-Burger", new BigDecimal("15.00"), null);
    private final Produto refri = new Produto(2, "Coca-Cola", new BigDecimal("6.00"), null);

    @Test
    void somaOsSubtotaisDosItens() {
        Pedido pedido = new Pedido(List.of(new ItemPedido(burger, 2), new ItemPedido(refri, 1)));
        assertEquals(new BigDecimal("36.00"), pedido.total());
    }
    @Test
    void pedidoVazioTemTotalZero() {
        assertEquals(BigDecimal.ZERO, new Pedido(List.of()).total());
    }
    @Test
    void recusaQuantidadeZero() {
        assertThrows(IllegalArgumentException.class, () -> new ItemPedido(burger, 0));
    }
    @Test
    void recusaPrecoNegativo() {
        assertThrows(IllegalArgumentException.class, () -> new Produto(0, "Erro", new BigDecimal("-1"), null));
    }
}
