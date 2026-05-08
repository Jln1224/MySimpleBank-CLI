import java.util.Scanner;

public class ContaCorrente extends ContaBancaria {
    private String numero;

    public ContaCorrente(String senha, String numero) {
        super(senha);
        this.numero = numero;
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

        if (valor > 0 && valor <= saldo) {
            saldo -= valor;
            incrementarTransacao();
            System.out.println("Saque de R$ " + valor + " realizado com sucesso!");
            return true;
        } else {
            System.out.println("Saldo insuficiente ou valor inválido!");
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
            System.out.println("=== EXTRATO CONTA CORRENTE ===");
            System.out.println("Número: " + numero);
            System.out.println("Saldo: R$ " + saldo);
            System.out.println("Transações realizadas: " + transacoesRealizadas);
            System.out.println("==============================");
        } else {
            System.out.println("Senha incorreta!");
        }
    }

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }
}