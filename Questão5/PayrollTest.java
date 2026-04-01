package Questão5;

public class PayrollTest {
    public static void main(String[] args) {
        SalariedEmployee func1 = new SalariedEmployee("Kaique", "Vale", "123.456.789-00", 800.00);
        HourlyEmployee func2 = new HourlyEmployee("Leticia", "Carvaljo", "987.654.321-11", 50.0, 45.0);
        CommissionEmployee func3 = new CommissionEmployee("Samela", "Farias", "456.123.789-22", 10000.0, 0.06);
        BasePlusCommissionEmployee func4 = new BasePlusCommissionEmployee("Luis Eric", "Barros", "321.654.987-33", 5000.0,
                0.1, 1200.0);

        Employee[] listaPagamento = { func1, func2, func3, func4 };

        System.out.println("- Folha de Pagamento -");

        for (Employee funcionarioAtual : listaPagamento) {
            System.out.println(funcionarioAtual.toString());
            System.out.printf("Valor a receber: R$ %.2f%n", funcionarioAtual.calcularGanhos());
            System.out.println("----------------------------------------------");
        }
    }
}