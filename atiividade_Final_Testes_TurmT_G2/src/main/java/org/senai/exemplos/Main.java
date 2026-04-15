package org.senai.exemplos;


public class Main {
    public static void main(String[] args) {
        Gerente func2 = new Gerente("Matheus", 10000, 20);
        func2.mostrarDados();
        func2.mostrarBonus();
        System.out.println("Valor a receber: " + func2.calcularBonus(10));

    }
}