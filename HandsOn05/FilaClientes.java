import java.util.LinkedList;
import java.util.Queue;

public class FilaClientes {
    public static void main(String[] args) {

        Queue<String> fila = new LinkedList<>();

        // Adicionando clientes
        fila.add("Cliente 1");
        fila.add("Cliente 2");
        fila.add("Cliente 3");
        fila.add("Cliente 4");
        fila.add("Cliente 5");

        // Próximo cliente
        System.out.println("Próximo cliente: " + fila.peek());

        // Atendendo clientes
        System.out.println("Atendendo: " + fila.poll());
        System.out.println("Atendendo: " + fila.poll());

        // Fila atualizada
        System.out.println("\nFila atualizada:");

        for (String cliente : fila) {
            System.out.println(cliente);
        }
    }
}