import java.util.Locale;

public class Main {

    public static void main(String[] args) {
        Locale.setDefault(Locale.US);

        ContaBancaria[] contas = {
            new ContaBancaria("José Almeida", 400.0),
            new ContaBancaria("Francisca Lima", 1200.0),
            new ContaBancaria("Raimundo Costa", 300.0),
            new ContaBancaria("Valéria Nunes", 150.0)
        };

        for (ContaBancaria conta : contas) {
            if (conta.getSaldo() < 500.0) {
                conta.depositar(100.0);
            }
        }

        for (ContaBancaria conta : contas) {
            System.out.printf("%s | %.1f%n", conta.getTitular(), conta.getSaldo());
        }
    }
}