package Questão5;

public class BasePlusCommissionEmployee extends CommissionEmployee {
    private double salarioBase;

    public BasePlusCommissionEmployee(String nome, String sobrenome, String cpf, double v, double t, double base) {
        super(nome, sobrenome, cpf, v, t);
        this.salarioBase = base;
    }

    @Override
    public double calcularGanhos() {
        return salarioBase + super.calcularGanhos();
    }

    @Override
    public String toString() {
        return String.format("%s\nPlus: Salário Base de R$ %.2f", super.toString(), salarioBase);
    }
}