package org.senai.exemplos;

public class Gerente  extends Funcionario {
    // Criação de construtor da classe gerente com extensão de atributos da superclasse Funcionario
    public Gerente(String nome, double salario) {
        super(nome, salario);
    }

    // Criação da variável bonusExtra junto com seu getter e setter para uso do metodo calcularBonus
    private double bonusExtra;

    public double getBonusExtra() {
        return bonusExtra;
    }
    public void setBonusExtra(double bonusExtra) {}



    @Override
    public double calcularBonus(double percentual) {
        // ERRO: variável não existe
        return getSalario() + (getSalario() * percentual) + bonusExtra;
    }

    public void mostrarBonus() {
        System.out.println("Bônus extra: " + bonusExtra);
    }


}

