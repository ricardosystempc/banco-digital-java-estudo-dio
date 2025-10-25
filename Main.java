// Main.java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite o nome do banco: ");
        String nomeBanco = scanner.nextLine();
        Banco banco = new Banco(nomeBanco);

        int contadorContas = 1;
        int opcao = -1;

        do {
            System.out.println("\n=== " + banco.getNome() + " ===");
            System.out.println("1 - Criar Cliente");
            System.out.println("2 - Criar Conta");
            System.out.println("3 - Depositar");
            System.out.println("4 - Sacar");
            System.out.println("5 - Transferir");
            System.out.println("6 - Listar contas");
            System.out.println("7 - Extrato");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");
            opcao = scanner.nextInt();
            scanner.nextLine(); // limpar buffer

            switch (opcao) {
                case 1:
                    System.out.print("Digite o nome do cliente: ");
                    String nome = scanner.nextLine();
                    System.out.print("Digite o CPF do cliente: ");
                    String cpf = scanner.nextLine();

                    if (banco.buscarCliente(cpf) != null) {
                        System.out.println("Cliente já cadastrado!");
                    } else {
                        System.out.println("Cliente cadastrado com sucesso!");
                        // Cliente será vinculado à conta na criação
                    }
                    break;

                case 2:
                    System.out.print("Digite o CPF do cliente para criar a conta: ");
                    String cpfConta = scanner.nextLine();
                    Cliente cliente = banco.buscarCliente(cpfConta);

                    if (cliente == null) {
                        System.out.println("Cliente não encontrado! Crie o cliente primeiro.");
                        break;
                    }

                    System.out.print("Tipo de conta (1-Corrente, 2-Poupança): ");
                    int tipo = scanner.nextInt();
                    scanner.nextLine(); // limpar buffer

                    Conta conta;
                    if (tipo == 1) {
                        conta = new ContaCorrente(cliente, contadorContas++);
                    } else {
                        conta = new ContaPoupanca(cliente, contadorContas++);
                    }

                    banco.adicionarConta(conta);
                    System.out.println("Conta criada com sucesso! Número: " + conta.getNumero());
                    break;

                case 3:
                    System.out.print("Digite o número da conta: ");
                    int numDep = scanner.nextInt();
                    scanner.nextLine();
                    Conta contaDep = banco.buscarConta(numDep);

                    if (contaDep != null) {
                        System.out.print("Digite o valor para depositar: ");
                        double valorDep = scanner.nextDouble();
                        contaDep.depositar(valorDep);
                    } else {
                        System.out.println("Conta não encontrada!");
                    }
                    break;

                case 4:
                    System.out.print("Digite o número da conta: ");
                    int numSaq = scanner.nextInt();
                    scanner.nextLine();
                    Conta contaSaq = banco.buscarConta(numSaq);

                    if (contaSaq != null) {
                        System.out.print("Digite o valor para sacar: ");
                        double valorSaq = scanner.nextDouble();
                        contaSaq.sacar(valorSaq);
                    } else {
                        System.out.println("Conta não encontrada!");
                    }
                    break;

                case 5:
                    System.out.print("Digite o número da conta de origem: ");
                    int numOrig = scanner.nextInt();
                    scanner.nextLine();
                    Conta contaOrig = banco.buscarConta(numOrig);

                    System.out.print("Digite o número da conta de destino: ");
                    int numDest = scanner.nextInt();
                    scanner.nextLine();
                    Conta contaDest = banco.buscarConta(numDest);

                    if (contaOrig != null && contaDest != null) {
                        System.out.print("Digite o valor para transferir: ");
                        double valorTrans = scanner.nextDouble();
                        contaOrig.transferir(contaDest, valorTrans);
                    } else {
                        System.out.println("Conta(s) não encontrada(s)!");
                    }
                    break;

                case 6:
                    banco.listarContas();
                    break;

                case 7:
                    System.out.print("Digite o número da conta: ");
                    int numExt = scanner.nextInt();
                    scanner.nextLine();
                    Conta contaExt = banco.buscarConta(numExt);

                    if (contaExt != null) {
                        contaExt.exibirExtrato();
                    } else {
                        System.out.println("Conta não encontrada!");
                    }
                    break;

                case 0:
                    System.out.println("Saindo...");
                    break;

                default:
                    System.out.println("Opção inválida!");
            }

        } while (opcao != 0);

        scanner.close();
    }
}
