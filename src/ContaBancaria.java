import java.util.Scanner;

public abstract class ContaBancaria {
    protected String senha;
    protected double saldo;
    protected int transacoesRealizadas;

    public ContaBancaria(String senha) {
        this.senha = senha;
        this.saldo = 0.0;
        this.transacoesRealizadas = 0;
        System.out.println("ContaBancaria criada com sucesso!");
    }

    // Métodos abstratos
    public abstract boolean saca(double valor);
    public abstract void deposita(double valor);
    public abstract void tiraExtrato();

    // Método para alterar senha
    public void alteraSenha(String novaSenha) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Digite a senha atual para confirmar: ");
        String senhaAtual = scanner.nextLine();

        if (senhaAtual.equals(this.senha)) {
            this.senha = novaSenha;
            System.out.println("Senha alterada com sucesso!");
            transacoesRealizadas++;
        } else {
            System.out.println("Senha atual incorreta! Senha não alterada.");
        }
    }

    // Getters e Setters básicos
    public String getSenha() {
        return senha;
    }

    public double getSaldo() {
        return saldo;
    }

    public int getTransacoesRealizadas() {
        return transacoesRealizadas;
    }

    public void incrementarTransacao() {
        this.transacoesRealizadas++;
    }
}