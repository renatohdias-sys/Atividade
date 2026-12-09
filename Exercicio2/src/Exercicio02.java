public class Exercicio02 {

    public static void main(String[] args) {

        // Criando o vetor de alunos
        Aluno[] alunos = {
            new Aluno("Luiz", 8.0, 9.0),
            new Aluno("Patrícia", 5.0, 6.0),
            new Aluno("Severino", 7.0, 7.5),
            new Aluno("Jackson", 9.5, 8.5)
        };

        System.out.println("Aprovados:");

        // Percorrendo o vetor
        for (Aluno aluno : alunos) {

            // Verificando se a média é maior ou igual a 7
            if (aluno.calcularMedia() >= 7.0) {
                System.out.println(aluno.getNome());
            }
        }
    }
}
