package org.senai.exemplos;

public class Main {
    public static void main(String[] args) {

        Gerente gerente = new Gerente("Priscila", 400.0, 400.0);

        gerente.mostrarDados();
        gerente.mostrarBonus();

        double total = gerente.calcularBonus(0);
        System.out.println("Salário com bônus: " + total);
    }
}