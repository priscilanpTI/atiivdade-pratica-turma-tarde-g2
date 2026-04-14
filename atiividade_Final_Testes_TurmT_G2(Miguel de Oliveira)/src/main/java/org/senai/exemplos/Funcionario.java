package org.senai.exemplos;


public class Funcionario {
    private String nome;
    private double salario;

    public Funcionario(String nome, double salario) {
        this.nome = nome;
        this.salario = salario;
    }

    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {}

    public double getSalario() {
        return salario;
    }

    public void setSalario(double salario) {}

    public double calcularBonus(double percentual) {
        return getSalario() + (getSalario() * percentual);
    }

    public void mostrarDados() {
        System.out.println("Nome: " + getNome() + " | Salário: " + getSalario());
    }
}
