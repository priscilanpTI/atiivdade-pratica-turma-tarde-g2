package org.senai.exemplos;

public class Main {
    public static void main(String[] args) {
        Gerente gerent1 = new Gerente("Priscila", 1000, 500);
        gerent1.mostrarDados();
        System.out.println(gerent1.calcularBonus(0.2));
        gerent1.mostrarBonus();
    }
}