package Questão5;

public class CommissionEmployee extends Employee {
    private double vendasBrutas;
    private double taxaComissao;

    public CommissionEmployee(String nome, String sobrenome, String cpf, double vendas, double taxa) {
        super(nome, sobrenome, cpf);
        this.vendasBrutas = vendas;
        this.taxaComissao = taxa;
    }

    @Override
    public double calcularGanhos() {
        return vendasBrutas * taxaComissao;
    }

    @Override
    public String toString() {
        return String.format("%s\nTipo: Comissionado | Vendas: R$ %.2f | Taxa: %.2f", super.toString(), vendasBrutas,
                taxaComissao);
    }
}
