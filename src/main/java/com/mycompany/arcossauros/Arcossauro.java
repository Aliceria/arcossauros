package com.mycompany.arcossauros;

public class Arcossauro {

    private String nome;
    private String caracteristica;

    public Arcossauro() {
    }

    public Arcossauro(String nome, String caracteristica) {
        this.nome = nome;
        this.caracteristica = caracteristica;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCaracteristica() {
        return caracteristica;
    }

    public void setCaracteristica(String caracteristica) {
        this.caracteristica = caracteristica;
    }

    public String exibirCaracteristicas() {
        return "Arcossauro: " + nome
                + "\nCaracteristica: " + caracteristica;
    }
}