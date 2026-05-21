import java.util.ArrayList;
import java.util.Scanner;

class Livro {

    private int codigo;
    private String titulo;
    private String autor;
    private boolean disponivel;

    public Livro(int codigo, String titulo, String autor) {
        this.codigo = codigo;
        this.titulo = titulo;
        this.autor = autor;
        this.disponivel = true;
    }

    public int getCodigo() {
        return codigo;
    }

    public boolean isDisponivel() {
        return disponivel;
    }

    public void emprestar() {

        if (disponivel) {
            disponivel = false;
            System.out.println("Livro emprestado com sucesso.");
        } else {
            System.out.println("Livro indisponível.");
        }
    }

    public void devolver() {
        disponivel = true;
        System.out.println("Livro devolvido com sucesso.");
    }

    @Override
    public String toString() {

        return "Código: " + codigo +
               " | Título: " + titulo +
               " | Autor: " + autor +
               " | Disponível: " + disponivel;
    }
}

public class Biblioteca {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<Livro> livros = new ArrayList<>();

        int opcao;

        do {

            System.out.println("\n===== MENU =====");
            System.out.println("1 - Cadastrar livro");
            System.out.println("2 - Listar livros");
            System.out.println("3 - Emprestar livro");
            System.out.println("4 - Devolver livro");
            System.out.println("0 - Sair");

            System.out.print("Escolha uma opção: ");
            opcao = sc.nextInt();

            switch (opcao) {

                case 1:

                    sc.nextLine();

                    System.out.print("Código: ");
                    int codigo = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Título: ");
                    String titulo = sc.nextLine();

                    System.out.print("Autor: ");
                    String autor = sc.nextLine();

                    Livro livro = new Livro(codigo, titulo, autor);

                    livros.add(livro);

                    System.out.println("Livro cadastrado com sucesso.");

                    break;

                case 2:

                    System.out.println("\n===== LISTA DE LIVROS =====");

                    for (Livro l : livros) {
                        System.out.println(l);
                    }

                    break;

                case 3:

                    System.out.print("Digite o código do livro: ");
                    int codEmprestar = sc.nextInt();

                    boolean encontradoEmprestar = false;

                    for (Livro l : livros) {

                        if (l.getCodigo() == codEmprestar) {

                            l.emprestar();
                            encontradoEmprestar = true;
                        }
                    }

                    if (!encontradoEmprestar) {
                        System.out.println("Livro não encontrado.");
                    }

                    break;

                case 4:

                    System.out.print("Digite o código do livro: ");
                    int codDevolver = sc.nextInt();

                    boolean encontradoDevolver = false;

                    for (Livro l : livros) {

                        if (l.getCodigo() == codDevolver) {

                            l.devolver();
                            encontradoDevolver = true;
                        }
                    }

                    if (!encontradoDevolver) {
                        System.out.println("Livro não encontrado.");
                    }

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