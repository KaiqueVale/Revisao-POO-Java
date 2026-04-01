package Questão4;

public class SavingsTest {
    public static void main(String[] args) {

        SavingsAccount poupador1 = new SavingsAccount(2000.00);
        SavingsAccount poupador2 = new SavingsAccount(3000.00);

        SavingsAccount.modificarTaxaJuros(0.04);

        System.out.println("- Relatório Mensal com juros de até 4% -");
        System.out.println("MÊS \t| POUPADOR 1 \t| POUPADOR 2");
        System.out.println("---------------------------------------");

        for (int i = 1; i <= 12; i++) {
            poupador1.calcularJuroMensal();
            poupador2.calcularJuroMensal();

            System.out.printf("%02d \t| R$ %.2f \t| R$ %.2f%n",
                    i, poupador1.getSaldoPoupanca(), poupador2.getSaldoPoupanca());
        }

        System.out.println("\n- Alteração de Taxa para 5% -");
        SavingsAccount.modificarTaxaJuros(0.05);

        poupador1.calcularJuroMensal();
        poupador2.calcularJuroMensal();

        System.out.printf("Novo Saldo POUPADOR 1: R$ %.2f%n", poupador1.getSaldoPoupanca());
        System.out.printf("Novo Saldo POUPADOR 2: R$ %.2f%n", poupador2.getSaldoPoupanca());
    }
}
