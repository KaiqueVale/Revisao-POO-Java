package Questão2;

public class Date {

    private int dia;
    private int mes;
    private int ano;

    public Date(int diaInformado, int mesInformado, int anoInformado) {
        setMes(mesInformado); 
        setDia(diaInformado); 
        setAno(anoInformado);
    }

    public int getDia() {
        return dia;
    }

    public void setDia(int d) {
        if (d >= 1 && d <= 31) {
            this.dia = d;
        } else {
            this.dia = 1; 
        }
    }

    public int getMes() {
        return mes;
    }

    public void setMes(int m) {
        if (m >= 1 && m <= 12) {
            this.mes = m;
        } else {
            this.mes = 1; 
        }
    }

    public int getAno() {
        return ano;
    }

    public void setAno(int a) {
        if (a > 0) {
            this.ano = a;
        }
    }

    public void displayDate() {
        System.out.printf("Data Formatada: %02d/%02d/%d%n", dia, mes, ano);
    }
}