import java.util.Locale;

public class Exercicio04 {

    public static void main(String[] args) {

        Livro[] livros = {
            new Livro("Dom Casmurro", "Machado de Assis", 35.90),
            new Livro("Java: Como Programar", "Deitel", 289.00),
            new Livro("O Cortiço", "Aluísio Azevedo", 29.90),
            new Livro("Memórias Póstumas de Brás Cubas",
                    "Machado de Assis", 42.50),
            new Livro("Lógica de Programação", "Forbellone", 89.90)
        };

        Livro maisCaro = livros[0];
        Livro maisBarato = livros[0];

        for (Livro livro : livros) {

            if (livro.getPreco() > maisCaro.getPreco()) {
                maisCaro = livro;
            }

            if (livro.getPreco() < maisBarato.getPreco()) {
                maisBarato = livro;
            }
        }

        System.out.printf(Locale.forLanguageTag("pt-BR"),
                "Mais caro: %s (R$ %.2f)%n",
                maisCaro.getTitulo(), maisCaro.getPreco());

        System.out.printf(Locale.forLanguageTag("pt-BR"),
                "Mais barato: %s (R$ %.2f)%n",
                maisBarato.getTitulo(), maisBarato.getPreco());
    }
}