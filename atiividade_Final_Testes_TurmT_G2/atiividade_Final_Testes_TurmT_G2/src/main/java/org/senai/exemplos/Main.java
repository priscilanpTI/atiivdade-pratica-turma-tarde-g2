package org.senai.exemplos;

public class Main {
    public static void main(String[] args) {
        Gerente gerente1 = new Gerente("Keyla", 5000, 1000);

        gerente1.mostrarDados();
        gerente1.mostrarBonus();

        double bonus = gerente1.calcularBonus(0.1);
        System.out.println("Total com bônus: " + bonus);
    }
}