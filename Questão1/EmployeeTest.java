package Questão1;

public class EmployeeTest {
    public static void main(String[] args) {
        
        Employee func01 = new Employee("Kaique", "Soares", 1621.00);
        Employee func02 = new Employee("Leticia", "Silva", 3242.55);

        System.out.println("- Relatório de faturamento anual -");
        System.out.printf("Funcionário: %s %s | Anual: R$ %.2f%n",
                func01.getPrimeiroNome(), func01.getSobrenome(), func01.obterGanhoAnual());

        System.out.printf("Funcionário: %s %s | Anual: R$ %.2f%n",
                func02.getPrimeiroNome(), func02.getSobrenome(), func02.obterGanhoAnual());

        func01.elevarSalario(10);
        func02.elevarSalario(10);

        System.out.println("\n - Valores atualizados com o aumento de 10% -");
        System.out.printf("%s %s -> Novo total anual: R$ %.2f%n",
                func01.getPrimeiroNome(), func01.getSobrenome(), func01.obterGanhoAnual());

        System.out.printf("%s %s -> Novo total anual: R$ %.2f%n",
                func02.getPrimeiroNome(), func02.getSobrenome(), func02.obterGanhoAnual());
    }
}