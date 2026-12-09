public class Main {

    static class Livro {
        private final String titulo;
        private final String autor;

        public Livro(String titulo, String autor) {
            this.titulo = titulo;
            this.autor = autor;
        }

        public String getTitulo() {
            return titulo;
        }

        public String getAutor() {
            return autor;
        }
    }

    public static int contarPorAutor(Livro[] livros, String autor) {
        if (livros == null || autor == null) {
            return 0;
        }

        int contador = 0;
        for (Livro livro : livros) {
            if (livro != null && autor.equals(livro.getAutor())) {
                contador++;
            }
        }
        return contador;
    }

    public static void main(String[] args) {
        Livro[] livros = {
            new Livro("Dom Casmurro", "Machado de Assis"),
            new Livro("Memórias Póstumas de Brás Cubas", "Machado de Assis"),
            new Livro("O Cortiço", "Aluísio Azevedo"),
            new Livro("Capitães da Areia", "Jorge Amado")
        };

        String autor1 = "Machado de Assis";
        String autor2 = "Clarice Lispector";

        System.out.printf("%s: %d livro(s)%n", autor1, contarPorAutor(livros, autor1));
        System.out.printf("%s: %d livro(s)%n", autor2, contarPorAutor(livros, autor2));
    }
}