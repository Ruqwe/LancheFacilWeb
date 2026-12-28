package br.com.lanchefacil.repository;

import br.com.lanchefacil.model.Entidade;
import java.sql.*;
import java.util.*;

/** Template Method: concentra o código JDBC; cada subclasse informa SQL e mapeamento. */
public abstract class JdbcRepository<T extends Entidade<T>> implements Repository<T> {
    protected abstract String select();
    protected abstract String colunaId();
    protected abstract String tabela();
    protected abstract String insert();
    protected abstract String update();
    protected abstract T mapear(ResultSet rs) throws SQLException;
    /** Valores na ordem das colunas do INSERT e do UPDATE (sem o id). */
    protected abstract Object[] valores(T item);

    public List<T> listar() { return consultar(select()); }

    public Optional<T> buscar(int id) {
        return consultar(select() + " WHERE " + colunaId() + " = ?", id).stream().findFirst();
    }

    public T salvar(T item) {
        boolean novo = item.id() == 0;
        List<Object> params = new ArrayList<>(Arrays.asList(valores(item)));
        if (!novo) params.add(item.id());
        int id = executar(novo ? insert() : update(), params.toArray());
        return novo ? item.comId(id) : item;
    }

    public void excluir(int id) {
        executar("DELETE FROM " + tabela() + " WHERE " + colunaId().replaceFirst("^.*\\.", "") + " = ?", id);
    }

    private List<T> consultar(String sql, Object... params) {
        try (Connection c = ConnectionFactory.abrir(); PreparedStatement s = c.prepareStatement(sql)) {
            preencher(s, params);
            try (ResultSet rs = s.executeQuery()) {
                List<T> lista = new ArrayList<>();
                while (rs.next()) lista.add(mapear(rs));
                return lista;
            }
        } catch (SQLException e) {
            throw new IllegalStateException("Erro ao consultar " + tabela(), e);
        }
    }

    private int executar(String sql, Object... params) {
        try (Connection c = ConnectionFactory.abrir();
             PreparedStatement s = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            preencher(s, params);
            s.executeUpdate();
            try (ResultSet rs = s.getGeneratedKeys()) {
                return rs.next() ? rs.getInt(1) : 0;
            }
        } catch (SQLException e) {
            throw new IllegalStateException("Erro ao gravar em " + tabela(), e);
        }
    }

    private static void preencher(PreparedStatement s, Object[] params) throws SQLException {
        for (int i = 0; i < params.length; i++) s.setObject(i + 1, params[i]);
    }
}
