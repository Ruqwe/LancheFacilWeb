package br.com.lanchefacil.model;

final class Texto {
    static String obrigatorio(String v, String campo) {
        if (v == null || v.isBlank()) throw new IllegalArgumentException(campo + " é obrigatório");
        return v.trim();
    }
}
