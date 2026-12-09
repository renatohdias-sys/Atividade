import java.util.Locale;

public class Main {

    public static int buscarPorConta(ContaBancaria[] contas, int numero) {
        if (contas == null) {
            return -1;
        }

        for (int i = 0; i < contas.length; i++) {
            if (contas[i] != null && contas[i].getConta() == numero) {
                return i;
            }
        }
        return -1;
    }

    public static void depositarPorNumero(ContaBancaria[] contas, int numero, double valor) {
        int indice = buscarPorConta(contas, numero);

        if (indice == -1) {
            System.out.printf("Conta %d não encontrada.%n", numero);
            return;
        }

        ContaBancaria contaEncontrada = contas[indice];
        System.out.printf("Conta %d encontrada na posição %d.%n", numero, indice);
        contaEncontrada.depositar(valor);
        System.out.printf("%s | %.1f%n", contaEncontrada.getTitular(), contaEncontrada.getSaldo());
    }

    public static void main(String[] args) {
        Locale.setDefault(Locale.US);

        ContaBancaria[] contas = {
            new ContaBancaria(10001, "José Almeida", 400.0),
            new ContaBancaria(10002, "Francisca Lima", 1200.0),
            new ContaBancaria(20011, "Raimundo Costa", 300.0),
            new ContaBancaria(10004, "Valéria Nunes", 150.0)
        };

        depositarPorNumero(contas, 20011, 250.0);
        depositarPorNumero(contas, 55555, 100.0);
    }
}