import java.util.Locale;

public class Exercicio03 {

    public static void main(String[] args) {

        // Criando o vetor com cinco livros
        Livro[] livros = {
            new Livro("Dom Casmurro", "Machado de Assis", 35.90),
            new Livro("Java: Como Programar", "Deitel", 289.00),
            new Livro("O Cortiço", "Aluísio Azevedo", 29.90),
            new Livro("Memórias Póstumas de Brás Cubas",
                    "Machado de Assis", 42.50),
            new Livro("Lógica de Programação", "Forbellone", 89.90)
        };

        double total = 0.0;

        // Somando os preços dos livros
        for (Livro livro : livros) {
            total += livro.getPreco();
        }

        // Calculando o preço médio
        double media = total / livros.length;

        // Exibindo os resultados
        System.out.printf(Locale.forLanguageTag("pt-BR"),
                "Total: R$ %.2f%n", total);

        System.out.printf(Locale.forLanguageTag("pt-BR"),
                "Preço médio: R$ %.2f%n", media);
    }
}