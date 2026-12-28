package br.com.lanchefacil.repository;

import br.com.lanchefacil.model.*;
import java.sql.*;

public class ProdutoJdbcRepository extends JdbcRepository<Produto> {
    protected String select() {
        return "SELECT p.*, c.nome_categoria FROM Produtos p LEFT JOIN Categorias c ON p.Categorias_id_categoria = c.id_categoria";
    }
    protected String colunaId() { return "p.id_produto"; }
    protected String tabela() { return "Produtos"; }
    protected String insert() { return "INSERT INTO Produtos (nome_produto, preco, Categorias_id_categoria) VALUES (?,?,?)"; }
    protected String update() { return "UPDATE Produtos SET nome_produto=?, preco=?, Categorias_id_categoria=? WHERE id_produto=?"; }
    protected Object[] valores(Produto p) {
        return new Object[]{p.nome(), p.preco(), p.categoria() == null ? null : p.categoria().id()};
    }
    protected Produto mapear(ResultSet rs) throws SQLException {
        int idCategoria = rs.getInt("Categorias_id_categoria");
        Categoria categoria = rs.wasNull() ? null : new Categoria(idCategoria, rs.getString("nome_categoria"));
        return new Produto(rs.getInt("id_produto"), rs.getString("nome_produto"), rs.getBigDecimal("preco"), categoria);
    }
}
