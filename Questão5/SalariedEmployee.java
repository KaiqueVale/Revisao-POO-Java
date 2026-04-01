package Questão5;

public class SalariedEmployee extends Employee {
    private double salarioSemanal;

    public SalariedEmployee(String nome, String sobrenome, String cpf, double salario) {
        super(nome, sobrenome, cpf);
        this.salarioSemanal = salario < 0 ? 0 : salario;
    }

    @Override
    public double calcularGanhos() {
        return salarioSemanal;
    }

    @Override
    public String toString() {
        return String.format("%s\nTipo: Assalariado | Fixo Semanal: R$ %.2f", super.toString(), salarioSemanal);
    }
}
