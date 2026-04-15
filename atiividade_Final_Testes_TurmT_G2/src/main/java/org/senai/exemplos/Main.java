package org.senai.exemplos;

public class Main {

    public static void main(String[] args) {
        Funcionario func1 = new Funcionario("Priscila", 3000) {
            @Override
            public double calcularBonus(double percentual) {
                return 0;
            }
        };
        func1.mostrarDados();

        Gerente gerente = new Gerente("Keyla", 3000);
        gerente.mostrarDados();
        gerente.mostrarBonus();
        double salarioComBonus = gerente.calcularBonus(0.1);
        System.out.println("Salário com bônus: " + salarioComBonus);

    }
}
