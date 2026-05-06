package com.mycompany.arcossauros;

public class Crocodilo extends Arcossauro {

    public Crocodilo() {
    }

    public Crocodilo(String nome, String caracteristica) {
        super(nome, caracteristica);
    }

    @Override
    public String exibirCaracteristicas() {
        return "Crocodilo: " + getNome()
                + "\nCaracteristica: " + getCaracteristica()
                + "\nOs crocodilos sao arcossauros que existem ate os dias atuais.";
    }
}