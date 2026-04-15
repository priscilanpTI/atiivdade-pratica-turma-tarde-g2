package org.senai.exemplos;

public class Main {
    public static void main(String[] args) {
        Funcionario func1 = new Funcionario("Priscila", "TI");
        func1.mostrarDados();

        Gerente gerente1 = new Gerente("Keyla", "TI");
        gerente1.mostrarBonus();
    }
}