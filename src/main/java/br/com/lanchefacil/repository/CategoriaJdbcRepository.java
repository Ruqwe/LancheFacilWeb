package br.com.lanchefacil.repository;

import br.com.lanchefacil.model.Categoria;
import java.sql.*;

public class CategoriaJdbcRepository extends JdbcRepository<Categoria> {
    protected String select() { return "SELECT * FROM Categorias"; }
    protected String colunaId() { return "id_categoria"; }
    protected String tabela() { return "Categorias"; }
    protected String insert() { return "INSERT INTO Categorias (nome_categoria) VALUES (?)"; }
    protected String update() { return "UPDATE Categorias SET nome_categoria=? WHERE id_categoria=?"; }
    protected Object[] valores(Categoria c) { return new Object[]{c.nome()}; }
    protected Categoria mapear(ResultSet rs) throws SQLException {
        return new Categoria(rs.getInt("id_categoria"), rs.getString("nome_categoria"));
    }
}
