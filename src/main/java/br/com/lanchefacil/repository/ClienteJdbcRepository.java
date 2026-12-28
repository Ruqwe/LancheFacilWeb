package br.com.lanchefacil.repository;

import br.com.lanchefacil.model.Cliente;
import java.sql.*;

public class ClienteJdbcRepository extends JdbcRepository<Cliente> {
    protected String select() { return "SELECT * FROM Clientes"; }
    protected String colunaId() { return "id_cliente"; }
    protected String tabela() { return "Clientes"; }
    protected String insert() { return "INSERT INTO Clientes (nome, telefone) VALUES (?,?)"; }
    protected String update() { return "UPDATE Clientes SET nome=?, telefone=? WHERE id_cliente=?"; }
    protected Object[] valores(Cliente c) { return new Object[]{c.nome(), c.telefone()}; }
    protected Cliente mapear(ResultSet rs) throws SQLException {
        return new Cliente(rs.getInt("id_cliente"), rs.getString("nome"), rs.getString("telefone"));
    }
}
