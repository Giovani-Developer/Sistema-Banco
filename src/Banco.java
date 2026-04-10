import java.util.ArrayList;
import java.util.Scanner;

public class Banco {
    public static void main(String[] args) {

        int opcao;
        Scanner sc = new Scanner(System.in);
        ArrayList<Cliente> listaClientes = new ArrayList<>();
        ArrayList<HistoricoTransacao> historicoTransacoes = new ArrayList<>();

        do {
            System.out.println("Bem-vindo ao Banco feito em Java!");
            System.out.println("-----------------------------");
            System.out.println("1. Adicionar cliente");
            System.out.println("2. Depositar");
            System.out.println("3. Sacar");
            System.out.println("4. Transferir");
            System.out.println("5. Ver Saldo");
            System.out.println("6. Ver Histórico de transações");
            System.out.println("0. Sair");
            opcao = sc.nextInt();
            sc.nextLine();

            if (opcao == 1) {
                System.out.println(">> Adicionar Cliente!");
                System.out.println("-----------------------------");
                System.out.print("Digite o nome do cliente: ");
                String nome = sc.nextLine();
                System.out.print("Digite CPF do cliente: ");
                String cpf = sc.nextLine();
                Cliente cliente = new Cliente(nome, cpf);
                listaClientes.add(cliente);
                cliente.mostrar();
                System.out.println("-----------------------------");

            } else if (opcao == 2) {
                System.out.println(">> Depositar!");
                System.out.println("-----------------------------");
                System.out.print("Digite CPF do cliente: ");
                String cpfBusca = sc.nextLine();
                boolean encontrado = false;

                for (Cliente c : listaClientes) {
                    if (c.getCpf().equals(cpfBusca)) {
                        encontrado = true;
                        System.out.println("1. Depositar em conta poupança");
                        System.out.println("2. Depositar em conta corrente");
                        int escolha = sc.nextInt();
                        sc.nextLine();
                        System.out.print("Digite o valor que deseja depositar: R$");
                        double valorDepositar = sc.nextDouble();
                        sc.nextLine();
                        if (escolha == 1) {
                            c.getContaPoupanca().depositar(valorDepositar);
                        } else if (escolha == 2) {
                            c.getContaCorrente().depositar(valorDepositar);
                        }
                    }
                }
                if (!encontrado) System.out.println("Cliente não encontrado.");

            } else if (opcao == 3) {
                System.out.println(">> Sacar!");
                System.out.println("-----------------------------");
                System.out.print("Digite CPF do cliente: ");
                String cpfBusca = sc.nextLine();
                boolean encontrado = false;

                for (Cliente c : listaClientes) {
                    if (c.getCpf().equals(cpfBusca)) {
                        encontrado = true;
                        System.out.println("1. Sacar da conta poupança");
                        System.out.println("2. Sacar da conta corrente");
                        int escolha = sc.nextInt();
                        sc.nextLine();
                        System.out.print("Digite o valor que deseja sacar: R$");
                        double valorSaque = sc.nextDouble();
                        sc.nextLine();
                        if (escolha == 1) {
                            c.getContaPoupanca().sacar(valorSaque);
                        } else if (escolha == 2) {
                            c.getContaCorrente().sacar(valorSaque);
                        }
                    }
                }
                if (!encontrado) System.out.println("Cliente não encontrado.");

            } else if (opcao == 4) {
                System.out.println(">> Transferir!");
                System.out.println("-----------------------------");
                System.out.print("Digite CPF do cliente de origem: ");
                String cpfOrigem = sc.nextLine();
                boolean encontradoOrigem = false;

                for (Cliente c : listaClientes) {
                    if (c.getCpf().equals(cpfOrigem)) {
                        encontradoOrigem = true;
                        System.out.print("Digite CPF do cliente de destino: ");
                        String cpfDestino = sc.nextLine();
                        boolean encontradoDestino = false;

                        for (Cliente d : listaClientes) {
                            if (d.getCpf().equals(cpfDestino)) {
                                encontradoDestino = true;
                                System.out.print("Digite o valor que deseja transferir: R$");
                                double valorTransferir = sc.nextDouble();
                                sc.nextLine();
                                boolean transferido = c.getContaCorrente().transferir(valorTransferir, d.getContaCorrente());

                                if (transferido) {
                                    HistoricoTransacao t = new HistoricoTransacao(c.getNome(), d.getNome(), valorTransferir);
                                    historicoTransacoes.add(t);
                                    System.out.println("Transferido: R$" + valorTransferir
                                            + " | Saldo atual: R$" + c.getContaCorrente().getSaldo());
                                } else {
                                    System.out.println("Transferência não realizada. Verifique o saldo e tente novamente.");
                                }
                            }
                        }
                        if (!encontradoDestino) System.out.println("Cliente de destino não encontrado.");
                    }
                }
                if (!encontradoOrigem) System.out.println("Cliente de origem não encontrado.");

            } else if (opcao == 5) {
                System.out.println(">> Ver saldo!");
                System.out.println("-----------------------------");
                System.out.print("Digite CPF do cliente: ");
                String cpfBusca = sc.nextLine();
                boolean encontrado = false;

                for (Cliente c : listaClientes) {
                    if (c.getCpf().equals(cpfBusca)) {
                        encontrado = true;
                        c.mostrar();
                    }
                }
                if (!encontrado) System.out.println("Cliente não encontrado.");

            } else if (opcao == 6) {
                System.out.println(">> Ver histórico de transações!");
                System.out.println("-----------------------------");
                System.out.print("Digite CPF do cliente: ");
                String cpfBusca = sc.nextLine();
                boolean encontrado = false;

                for (Cliente c : listaClientes) {
                    if (c.getCpf().equals(cpfBusca)) {
                        encontrado = true;
                        if (historicoTransacoes.isEmpty()) {
                            System.out.println("Nenhuma transação registrada.");
                        } else {
                            for (HistoricoTransacao t : historicoTransacoes) {
                                System.out.println("Origem: " + t.getOrigem()
                                        + " | Destino: " + t.getDestino()
                                        + " | Valor: R$" + t.getValor());
                            }
                        }
                    }
                }
                if (!encontrado) System.out.println("Cliente não encontrado.");
            }

        } while (opcao != 0);

        System.out.println("---- Resumo final ----");
        for (Cliente c : listaClientes) {
            c.mostrar();
        }
        sc.close();
    }
}