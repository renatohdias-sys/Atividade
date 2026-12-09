public class AlunoMedia {
    public static void main(String[] args) {

        Aluno[] alunos = new Aluno[4];
        alunos [0] = new Aluno("Luiz", 8.5, 9.0);
        alunos [1] = new Aluno("Patricia", 5.5, 6.0);
        alunos [2] = new Aluno("Severino", 7.25, 7.5);
        alunos [3] = new Aluno("Jackson", 9.0, 8.5);

        for(int i = 0; i < alunos.length; i++) {
            System.out.println("Aluno: " + alunos[i].getNome() + " | média: " + alunos[i].calcularMedia());
        }
    }
}