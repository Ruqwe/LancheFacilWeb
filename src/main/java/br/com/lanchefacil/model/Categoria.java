package br.com.lanchefacil.model;

public record Categoria(int id, String nome) implements Entidade<Categoria> {
    public Categoria comId(int novo) { return new Categoria(novo, nome); }
}
