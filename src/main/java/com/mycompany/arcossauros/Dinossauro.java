package com.mycompany.arcossauros;

public class Dinossauro extends Arcossauro {

    public Dinossauro() {
    }

    public Dinossauro(String nome, String caracteristica) {
        super(nome, caracteristica);
    }

    @Override
    public String exibirCaracteristicas() {
        return "Dinossauro: " + getNome()
                + "\nCaracteristica: " + getCaracteristica()
                + "\nOs dinossauros fazem parte do grupo dos arcossauros.";
    }
}