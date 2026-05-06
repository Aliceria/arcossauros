package com.mycompany.arcossauros;

public class Ornitisquio extends Dinossauro {

    public Ornitisquio() {
    }

    public Ornitisquio(String nome, String caracteristica) {
        super(nome, caracteristica);
    }

    @Override
    public String exibirCaracteristicas() {
        return "Ornitisquio: " + getNome()
                + "\nCaracteristica: " + getCaracteristica()
                + "\nOrnitisquios sao um tipo de dinossauro geralmente herbivoro.";
    }
}