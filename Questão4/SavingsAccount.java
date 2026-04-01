package Questão4;

public class SavingsAccount {
    private static double taxaJurosAnual;
    private double saldoPoupanca;

    public SavingsAccount(double saldoInicial) {
        this.saldoPoupanca = saldoInicial > 0 ? saldoInicial : 0;
    }

    public void calcularJuroMensal() {
        double juro = (this.saldoPoupanca * taxaJurosAnual) / 12;
        this.saldoPoupanca += juro;
    }

    public static void modificarTaxaJuros(double novaTaxa) {
        taxaJurosAnual = novaTaxa;
    }

    public double getSaldoPoupanca() {
        return saldoPoupanca;
    }
}