package com.mycompany.arcossauros;

public class Tecodonte extends Arcossauro {

    public Tecodonte() {
    }

    public Tecodonte(String nome, String caracteristica) {
        super(nome, caracteristica);
    }

    @Override
    public String exibirCaracteristicas() {
        return "Tecodonte: " + getNome()
                + "\nCaracteristica: " + getCaracteristica()
                + "\nOs tecodontes sao considerados ancestrais de outros arcossauros.";
    }
}