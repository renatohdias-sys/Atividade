public class Main {

    public static void main(String[] args) {
        Funcionario[] funcionarios = {
            new Funcionario("Ricardo", 2500.00),
            new Funcionario("Tereza", 3200.00),
            new Funcionario("Josué", 4100.00),
            new Funcionario("Marlene", 1800.00)
        };

        funcionarios[0].aplicarAumento(40.0);

        for (Funcionario f : funcionarios) {
            double salarioAntes = f.getSalario();
            if (f.aplicarAumento(10.0)) {
                double salarioDepois = f.getSalario();
                System.out.printf(
                    "%s | %s -> %s%n",
                    f.getNome(),
                    f.formatarMoeda(salarioAntes),
                    f.formatarMoeda(salarioDepois)
                );
            }
        }
    }
}