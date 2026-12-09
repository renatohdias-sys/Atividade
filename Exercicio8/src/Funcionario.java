import java.util.Locale;

public class Funcionario {
    private final String nome;
    private double salario;

    public Funcionario(String nome, double salario) {
        this.nome = nome;
        this.salario = salario;
    }

    public String getNome() {
        return nome;
    }

    public double getSalario() {
        return salario;
    }

    public boolean aplicarAumento(double percentual) {
        if (percentual <= 0 || percentual > 30) {
            System.out.println("Percentual inválido.");
            return false;
        }
        this.salario += this.salario * (percentual / 100.0);
        return true;
    }

    public String formatarMoeda(double valor) {
        return String.format(Locale.forLanguageTag("pt-BR"), "R$ %.2f", valor);
    }
}