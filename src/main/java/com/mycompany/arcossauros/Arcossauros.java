/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.arcossauros;

/**
 *
 * @author Marcos
 */
public class Arcossauros {

    public static void main(String[] args) {

        Arcossauro tecodonte = new Tecodonte("Tecodonte", "Antepassado dos arcossauros");
        Arcossauro pterossauro = new Pterossauro("Pterossauro", "Reptil voador");
        Arcossauro crocodilo = new Crocodilo("Crocodilo", "Reptil semiaquatico");
        Arcossauro dinossauro = new Dinossauro("Dinossauro", "Grupo muito diverso de arcossauros");

        Dinossauro saurisquio = new Saurisquio("Tiranossauro Rex", "Dinossauro carnivoro");
        Dinossauro ornitisquio = new Ornitisquio("Triceratops", "Dinossauro herbivoro");

        System.out.println("=== HIERARQUIA DOS ARCOSSAUROS ===");
        System.out.println();

        System.out.println(tecodonte.exibirCaracteristicas());
        System.out.println();

        System.out.println(pterossauro.exibirCaracteristicas());
        System.out.println();

        System.out.println(crocodilo.exibirCaracteristicas());
        System.out.println();

        System.out.println(dinossauro.exibirCaracteristicas());
        System.out.println();

        System.out.println(saurisquio.exibirCaracteristicas());
        System.out.println();

        System.out.println(ornitisquio.exibirCaracteristicas());
    }
}