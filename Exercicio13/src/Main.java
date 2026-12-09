import java.util.Locale;

public class Main {

    private static String formatarMoeda(double valor) {
        return String.format(Locale.forLanguageTag("pt-BR"), "R$ %.2f", valor);
    }

    public static void exibirFaixaSalarial(Funcionario[] funcionarios, double minimo, double maximo) {
        System.out.printf("Faixa de %s a %s:%n", formatarMoeda(minimo), formatarMoeda(maximo));

        int encontrados = 0;
        if (funcionarios != null) {
            for (Funcionario f : funcionarios) {
                if (f != null && f.getSalario() >= minimo && f.getSalario() <= maximo) {
                    System.out.printf("%s | %s%n", f.getNome(), formatarMoeda(f.getSalario()));
                    encontrados++;
                }
            }
        }

        if (encontrados == 0) {
            System.out.println("Nenhum funcionário nessa faixa.");
        } else {
            System.out.printf("Encontrados: %d%n", encontrados);
        }
    }

    public static void main(String[] args) {
        Funcionario[] funcionarios = {
            new Funcionario("Ricardo", 2500.00),
            new Funcionario("Tereza", 3200.00),
            new Funcionario("Josué", 4100.00),
            new Funcionario("Marlene", 1800.00)
        };

        exibirFaixaSalarial(funcionarios, 2000.00, 3500.00);
        exibirFaixaSalarial(funcionarios, 5000.00, 8000.00);
    }
}