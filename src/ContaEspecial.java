import java.util.Scanner;

public class ContaEspecial extends ContaBancaria {
    private String numero;
    private double limite;

    public ContaEspecial(String senha, String numero, double limite) {
        super(senha);
        this.numero = numero;
        this.limite = limite;
    }

    @Override
    public boolean saca(double valor) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Digite a senha da conta: ");
        String senhaDigitada = scanner.nextLine();

        if (!senhaDigitada.equals(senha)) {
            System.out.println("Senha incorreta!");
            return false;
        }

        double saldoDisponivel = saldo + limite;
        if (valor > 0 && valor <= saldoDisponivel) {
            saldo -= valor;
            incrementarTransacao();
            System.out.println("Saque de R$ " + valor + " realizado com sucesso!");
            return true;
        } else {
            System.out.println("Saldo + limite insuficiente ou valor inválido!");
            return false;
        }
    }

    @Override
    public void deposita(double valor) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Digite a senha da conta: ");
        String senhaDigitada = scanner.nextLine();

        if (senhaDigitada.equals(senha)) {
            if (valor > 0) {
                saldo += valor;
                incrementarTransacao();
                System.out.println("Depósito de R$ " + valor + " realizado com sucesso!");
            } else {
                System.out.println("Valor inválido!");
            }
        } else {
            System.out.println("Senha incorreta!");
        }
    }

    @Override
    public void tiraExtrato() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Digite a senha da conta: ");
        String senhaDigitada = scanner.nextLine();

        if (senhaDigitada.equals(senha)) {
            double totalDisponivel = saldo + limite;
            System.out.println("=== EXTRATO CONTA ESPECIAL ===");
            System.out.println("Número: " + numero);
            System.out.println("Saldo: R$ " + saldo);
            System.out.println("Limite: R$ " + limite);
            System.out.println("Total disponível: R$ " + totalDisponivel);
            System.out.println("Transações realizadas: " + transacoesRealizadas);
            System.out.println("==============================");
        } else {
            System.out.println("Senha incorreta!");
        }
    }

    // Getters e Setters
    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    public double getLimite() {
        return limite;
    }

    public void setLimite(double limite) {
        this.limite = limite;
    }
}