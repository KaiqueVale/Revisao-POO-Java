package Questão2;

public class DateTest {
    public static void main(String[] args) {

        Date hoje = new Date(1, 4, 2026);
        System.out.println("- Teste 01: data correta -");
        hoje.displayDate();

        Date erro = new Date(45, 13, 2024);
        System.out.println("\n- Teste 02: dados inválidos -");
        erro.displayDate();

        System.out.println("\n- Teste 03: Ajustando via Setters -");
        erro.setDia(25);
        erro.setMes(12);
        erro.displayDate();
    }
}