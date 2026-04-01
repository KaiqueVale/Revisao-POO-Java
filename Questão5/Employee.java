package Questão5;

public abstract class Employee {
    private String pNome;
    private String uNome;
    private String idCpf;

    public Employee(String nome, String sobrenome, String cpf) {
        this.pNome = nome;
        this.uNome = sobrenome;
        this.idCpf = cpf;
    }

    // Métodos de acesso
    public String getpNome() {
        return pNome;
    }

    public String getuNome() {
        return uNome;
    }

    public String getIdCpf() {
        return idCpf;
    }

    public abstract double calcularGanhos();

    @Override
    public String toString() {
        return String.format("Colaborador: %s %s\nCPF: %s", pNome, uNome, idCpf);
    }
}
