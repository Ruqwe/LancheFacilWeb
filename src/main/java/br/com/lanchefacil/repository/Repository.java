package br.com.lanchefacil.repository;

import br.com.lanchefacil.model.Entidade;
import java.util.List;
import java.util.Optional;

public interface Repository<T extends Entidade<T>> {
    List<T> listar();
    Optional<T> buscar(int id);
    T salvar(T item);
    void excluir(int id);
}
