import java.util.ArrayList;
import java.util.Scanner;

enum StatusPedido {
    PENDENTE,
    PREPARANDO,
    FINALIZADO
}
class Pedido {

    private int numero;
    private String cliente;
    private String item;
    private double valor;
    private StatusPedido status;

    public Pedido(int numero, String cliente, String item, double valor) {
        this.numero = numero;
        this.cliente = cliente;
        this.item = item;
        this.valor = valor;
        this.status = StatusPedido.PENDENTE;
    }

    public int getNumero() {
        return numero;
    }

    public double getValor() {
        return valor;
    }

    public void setStatus(StatusPedido status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "Pedido: " + numero +
               " | Cliente: " + cliente +
               " | Item: " + item +
               " | Valor: R$ " + valor +
               " | Status: " + status;
    }
}

public class SistemaLanchonete {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<Pedido> pedidos = new ArrayList<>();

        int opcao;

        do {

            System.out.println("\n1 - Cadastrar pedido");
            System.out.println("2 - Listar pedidos");
            System.out.println("3 - Atualizar status");
            System.out.println("4 - Buscar pedido");
            System.out.println("5 - Valor total");
            System.out.println("0 - Sair");

            opcao = sc.nextInt();

            switch (opcao) {

                case 1:

                    sc.nextLine();

                    System.out.print("Número do pedido: ");
                    int numero = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Cliente: ");
                    String cliente = sc.nextLine();

                    System.out.print("Item: ");
                    String item = sc.nextLine();

                    System.out.print("Valor: ");
                    double valor = sc.nextDouble();

                    pedidos.add(new Pedido(numero, cliente, item, valor));

                    System.out.println("Pedido cadastrado.");
                    break;

                case 2:

                    for (Pedido pedido : pedidos) {
                        System.out.println(pedido);
                    }

                    break;

                case 3:

                    System.out.print("Número do pedido: ");
                    int numStatus = sc.nextInt();

                    for (Pedido pedido : pedidos) {

                        if (pedido.getNumero() == numStatus) {

                            System.out.println("1 - PENDENTE");
                            System.out.println("2 - PREPARANDO");
                            System.out.println("3 - FINALIZADO");

                            int status = sc.nextInt();

                            switch (status) {
                                case 1:
                                    pedido.setStatus(StatusPedido.PENDENTE);
                                    break;

                                case 2:
                                    pedido.setStatus(StatusPedido.PREPARANDO);
                                    break;

                                case 3:
                                    pedido.setStatus(StatusPedido.FINALIZADO);
                                    break;
                            }

                            System.out.println("Status atualizado.");
                        }
                    }

                    break;

                case 4:

                    System.out.print("Número do pedido: ");
                    int busca = sc.nextInt();

                    for (Pedido pedido : pedidos) {
                        if (pedido.getNumero() == busca) {
                            System.out.println(pedido);
                        }
                    }

                    break;

                case 5:

                    double total = 0;

                    for (Pedido pedido : pedidos) {
                        total += pedido.getValor();
                    }

                    System.out.println("Valor total: R$ " + total);

                    break;

                case 0:
                    System.out.println("Sistema encerrado.");
                    break;

                default:
                    System.out.println("Opção inválida.");
            }

        } while (opcao != 0);

        sc.close();
    }
}