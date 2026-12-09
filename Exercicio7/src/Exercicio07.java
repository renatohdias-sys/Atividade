import java.util.Locale;

public class Exercicio07 {

    public static void main(String[] args) {

        Funcionario[] funcionarios = {
            new Funcionario("Ricardo", 2500.00),
            new Funcionario("Tereza", 3200.00),
            new Funcionario("Josué", 4100.00),
            new Funcionario("Marlene", 1800.00)
        };

        // Teste de aumento de 40% no primeiro funcionário
        boolean resultado = funcionarios[0].aplicarAumento(40);

        if (!resultado) {
            System.out.println("Percentual inválido.");
        }

        // Aplicar aumento de 10% a todos os funcionários
        for (Funcionario funcionario : funcionarios) {

            double salarioAntes = funcionario.getSalario();

            funcionario.aplicarAumento(10);

            double salarioDepois = funcionario.getSalario();

            System.out.printf(
                Locale.forLanguageTag("pt-BR"),
                "%s | R$ %.2f -> R$ %.2f%n",
                funcionario.getNome(),
                salarioAntes,
                salarioDepois
            );
        }
    }
}
