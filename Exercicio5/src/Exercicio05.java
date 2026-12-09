
public class Exercicio05 {

    public static void main(String[] args) {

        // Criando o vetor de livros
        Livro[] livros = {
            new Livro("Dom Casmurro", "Machado de Assis", 35.90),
            new Livro("Java: Como Programar", "Deitel", 289.00),
            new Livro("O Cortiço", "Aluísio Azevedo", 29.90),
            new Livro("Memórias Póstumas de Brás Cubas",
                    "Machado de Assis", 42.50),
            new Livro("Lógica de Programação", "Forbellone", 89.90)
        };

        // Contador de livros
        int contador = 0;

        // Percorrendo o vetor
        for (Livro livro : livros) {

            if (livro.getPreco() > 50.00) {
                contador++;
            }
        }

        // Exibindo o resultado
        System.out.println(
            "Livros acima de R$ 50,00: " + contador
        );
    }
}
