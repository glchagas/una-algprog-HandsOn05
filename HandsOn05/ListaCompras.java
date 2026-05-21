import java.util.ArrayList;

public class ListaCompras {
    public static void main(String[] args) {

        ArrayList<String> produtos = new ArrayList<>();

        // Adicionando produtos
        produtos.add("Arroz");
        produtos.add("Feijão");
        produtos.add("Macarrão");
        produtos.add("Leite");
        produtos.add("Café");

        // Mostrando produtos
        System.out.println("Lista de compras:");
        for (String produto : produtos) {
            System.out.println("- " + produto);
        }

        // Quantidade total
        System.out.println("Quantidade total: " + produtos.size());
    }
}
