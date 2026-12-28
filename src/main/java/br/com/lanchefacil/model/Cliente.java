package br.com.lanchefacil.model;

public record Cliente(int id, String nome, String telefone) implements Entidade<Cliente> {
    public Cliente { nome = Texto.obrigatorio(nome, "Nome"); }
    public Cliente comId(int novo) { return new Cliente(novo, nome, telefone); }
}
