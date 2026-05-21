import java.util.HashSet;

public class PresencaAlunos {
    public static void main(String[] args) {

        HashSet<String> alunos = new HashSet<>();

        alunos.add("Maria");
        alunos.add("João");
        alunos.add("Carlos");
        alunos.add("Maria");
        alunos.add("João");

        System.out.println("Lista de alunos presentes:");

        for (String aluno : alunos) {
            System.out.println(aluno);
        }

        System.out.println("Quantidade de alunos: " + alunos.size());
    }
}