package Questão5;

public class HourlyEmployee extends Employee {
    private double valorHora;
    private double horasMes;

    public HourlyEmployee(String nome, String sobrenome, String cpf, double vh, double hm) {
        super(nome, sobrenome, cpf);
        this.valorHora = vh;
        this.horasMes = hm;
    }

    @Override
    public double calcularGanhos() {
        if (horasMes <= 40) {
            return valorHora * horasMes;
        } else {
            return (40 * valorHora) + ((horasMes - 40) * valorHora * 1.5);
        }
    }

    @Override
    public String toString() {
        return String.format("%s\nTipo: Horista | Horas: %.1f | R$/h: %.2f", super.toString(), horasMes, valorHora);
    }
}