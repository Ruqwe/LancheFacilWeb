package br.com.lanchefacil.repository;

import br.com.lanchefacil.model.*;
import java.sql.*;

public class PedidoJdbcRepository {
    /** Grava o pedido e os itens na mesma transação. */
    public int salvar(int idCliente, Pedido pedido) {
        try (Connection c = ConnectionFactory.abrir()) {
            c.setAutoCommit(false); // fechar sem commit desfaz a transação no MySQL
            int id;
            try (PreparedStatement s = c.prepareStatement(
                    "INSERT INTO Pedidos (data_pedido, Clientes_id_cliente) VALUES (CURRENT_DATE, ?)",
                    Statement.RETURN_GENERATED_KEYS)) {
                s.setInt(1, idCliente);
                s.executeUpdate();
                try (ResultSet rs = s.getGeneratedKeys()) { rs.next(); id = rs.getInt(1); }
            }
            try (PreparedStatement s = c.prepareStatement(
                    "INSERT INTO Itens_Pedidos (quantidade, preco_unitario, Pedidos_id_pedido, Produtos_id_produto) VALUES (?,?,?,?)")) {
                for (ItemPedido item : pedido.itens()) {
                    s.setInt(1, item.quantidade());
                    s.setBigDecimal(2, item.produto().preco());
                    s.setInt(3, id);
                    s.setInt(4, item.produto().id());
                    s.executeUpdate();
                }
            }
            c.commit();
            return id;
        } catch (SQLException e) {
            throw new IllegalStateException("Erro ao gravar pedido", e);
        }
    }
}
