
import java.util.Locale;

public class Exercicio06 {

    // Método para buscar um aluno pelo nome
    public static int buscarPorNome(Aluno[] alunos, String nome) {

        for (int i = 0; i < alunos.length; i++) {

            if (alunos[i].getNome().equals(nome)) {
                return i;
            }
        }

        return -1;
    }

    public static void main(String[] args) {

        // Vetor com os quatro alunos do Exercício 1
        Aluno[] alunos = {
            new Aluno("Luiz", 8.0, 9.0),
            new Aluno("Patrícia", 5.0, 6.0),
            new Aluno("Severino", 7.0, 7.5),
            new Aluno("Jackson", 9.5, 8.5)
        };

        // Teste 1: buscar Severino
        int posicao = buscarPorNome(alunos, "Severino");

        if (posicao != -1) {
            System.out.printf(Locale.US,
                    "%s | média: %.2f%n",
                    alunos[posicao].getNome(),
                    alunos[posicao].calcularMedia());
        } else {
            System.out.println("Severino: aluno não encontrado.");
        }

        // Teste 2: buscar Fernanda
        posicao = buscarPorNome(alunos, "Fernanda");

        if (posicao != -1) {
            System.out.printf(Locale.US,
                    "%s | média: %.2f%n",
                    alunos[posicao].getNome(),
                    alunos[posicao].calcularMedia());
        } else {
            System.out.println("Fernanda: aluno não encontrado.");
        }
    }
}
