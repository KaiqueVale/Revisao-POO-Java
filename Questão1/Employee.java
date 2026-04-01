package Questão1;

public class Employee {

    private String primeiroNome;
    private String sobrenome;
    private double salarioMensal;

    public Employee(String nome, String ultimoNome, double valorSalario) {
        this.primeiroNome = nome;
        this.sobrenome = ultimoNome;

        if (valorSalario > 0.0) {
            this.salarioMensal = valorSalario;
        } else {
            this.salarioMensal = 0.0;
        }
    }

    public String getPrimeiroNome() {
        return primeiroNome;
    }

    public void setPrimeiroNome(String nome) {
        this.primeiroNome = nome;
    }

    public String getSobrenome() {
        return sobrenome;
    }

    public void setSobrenome(String ultimo) {
        this.sobrenome = ultimo;
    }

    public double getSalarioMensal() {
        return salarioMensal;
    }

    public void setSalarioMensal(double novoSalario) {

        if (novoSalario > 0.0) {
            this.salarioMensal = novoSalario;
        }
    }

    public double obterGanhoAnual() {
        return this.salarioMensal * 12;
    }

    public void elevarSalario(double porcentagem) {
        double fatorAumento = 1 + (porcentagem / 100);
        this.salarioMensal = this.salarioMensal * fatorAumento;
    }
}