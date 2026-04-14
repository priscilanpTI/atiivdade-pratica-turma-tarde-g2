package org.senai.exemplos;


public class Main {
    public static void main(String[] args) {
        Funcionario func1 = new Funcionario("Priscila", 2500);
        func1.calcularBonus(10);
        func1.mostrarDados();


        Gerente manager1 = new Gerente("Keyla", 4500);
        manager1.mostrarDados();
        manager1.calcularBonus(10);
        manager1.setBonusExtra(100);
        manager1.mostrarBonus();
        manager1.mostrarDados();


    }
}