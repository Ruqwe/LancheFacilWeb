package br.com.lanchefacil.repository;

import br.com.lanchefacil.model.Entidade;
import java.util.*;

public class MemoriaRepository<T extends Entidade<T>> implements Repository<T> {
    private final Map<Integer, T> dados = new LinkedHashMap<>();
    private int ultimoId;

    public List<T> listar() { return List.copyOf(dados.values()); }
    public Optional<T> buscar(int id) { return Optional.ofNullable(dados.get(id)); }
    public T salvar(T item) {
        T salvo = item.id() == 0 ? item.comId(++ultimoId) : item;
        dados.put(salvo.id(), salvo);
        return salvo;
    }
    public void excluir(int id) { dados.remove(id); }
}
