package com.mycompany.arcossauros;

public class Saurisquio extends Dinossauro {

    public Saurisquio() {
    }

    public Saurisquio(String nome, String caracteristica) {
        super(nome, caracteristica);
    }

    @Override
    public String exibirCaracteristicas() {
        return "Saurisquio: " + getNome()
                + "\nCaracteristica: " + getCaracteristica()
                + "\nSaurisquios sao um tipo de dinossauro. Um exemplo e o Tiranossauro Rex.";
    }
}