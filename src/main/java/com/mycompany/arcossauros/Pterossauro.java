package com.mycompany.arcossauros;

public class Pterossauro extends Arcossauro {

    public Pterossauro() {
    }

    public Pterossauro(String nome, String caracteristica) {
        super(nome, caracteristica);
    }

    @Override
    public String exibirCaracteristicas() {
        return "Pterossauro: " + getNome()
                + "\nCaracteristica: " + getCaracteristica()
                + "\nOs pterossauros eram arcossauros capazes de voar.";
    }
}