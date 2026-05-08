import java.util.Scanner;

public class TesteContas {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Quantas contas deseja criar? ");
        int quantidadeContas = scanner.nextInt();
        scanner.nextLine();

        ContaBancaria[] contas = new ContaBancaria[quantidadeContas];

        for (int i = 0; i < quantidadeContas; i++) {
            System.out.println("\n--- Conta " + (i + 1) + " ---");
            System.out.print("Digite a senha da conta: ");
            String senha = scanner.nextLine();

            System.out.print("Tipo de conta (1-ContaCorrente, 2-ContaEspecial): ");
            int tipo = scanner.nextInt();
            scanner.nextLine(); // Limpar buffer

            if (tipo == 1) {
                System.out.print("Digite o número da conta: ");
                String numero = scanner.nextLine();
                contas[i] = new ContaCorrente(senha, numero);
            } else if (tipo == 2) {
                System.out.print("Digite o número da conta: ");
                String numero = scanner.nextLine();
                System.out.print("Digite o limite da conta: ");
                double limite = scanner.nextDouble();
                scanner.nextLine(); // Limpar buffer
                contas[i] = new ContaEspecial(senha, numero, limite);
            }
        }

        System.out.println("\n=== INFORMAÇÕES DAS CONTAS CRIADAS ===");
        for (int i = 0; i < contas.length; i++) {
            System.out.println("\nConta " + (i + 1) + ":");
            System.out.println("Saldo: R$ " + contas[i].getSaldo());
            System.out.println("Transações: " + contas[i].getTransacoesRealizadas());

            if (contas[i] instanceof ContaCorrente) {
                ContaCorrente cc = (ContaCorrente) contas[i];
                System.out.println("Número: " + cc.getNumero());
                System.out.println("Tipo: Conta Corrente");
            } else if (contas[i] instanceof ContaEspecial) {
                ContaEspecial ce = (ContaEspecial) contas[i];
                System.out.println("Número: " + ce.getNumero());
                System.out.println("Limite: R$ " + ce.getLimite());
                System.out.println("Tipo: Conta Especial");
            }
        }

        // Menu de operações
        while (true) {
            System.out.println("\n=== MENU DE OPERAÇÕES ===");
            System.out.println("1 - Saque");
            System.out.println("2 - Depósito");
            System.out.println("3 - Extrato");
            System.out.println("4 - Alterar senha");
            System.out.println("5 - Sair");
            System.out.print("Escolha uma opção: ");

            int opcao = scanner.nextInt();
            scanner.nextLine();

            if (opcao == 5) break;

            System.out.print("Número da conta (1 a " + contas.length + "): ");
            int numConta = scanner.nextInt() - 1;
            scanner.nextLine();

            if (numConta < 0 || numConta >= contas.length) {
                System.out.println("Conta inválida!");
                continue;
            }

            switch (opcao) {
                case 1:
                    System.out.print("Valor do saque: ");
                    double valorSaque = scanner.nextDouble();
                    contas[numConta].saca(valorSaque);
                    break;
                case 2:
                    System.out.print("Valor do depósito: ");
                    double valorDeposito = scanner.nextDouble();
                    contas[numConta].deposita(valorDeposito);
                    break;
                case 3:
                    contas[numConta].tiraExtrato();
                    break;
                case 4:
                    System.out.print("Nova senha: ");
                    String novaSenha = scanner.nextLine();
                    contas[numConta].alteraSenha(novaSenha);
                    break;
                default:
                    System.out.println("Opção inválida!");
            }
        }


        System.out.println("\n=== RELATÓRIO FINAL DE TRANSAÇÕES ===");
        int totalTransacoes = 0;
        for (int i = 0; i < contas.length; i++) {
            System.out.println("Conta " + (i + 1) + ": " + contas[i].getTransacoesRealizadas() + " transações");
            totalTransacoes += contas[i].getTransacoesRealizadas();
        }
        System.out.println("Total de transações em todas as contas: " + totalTransacoes);

        scanner.close();
    }
}