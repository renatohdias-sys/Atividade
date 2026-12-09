import java.util.Arrays;

public class Main {

    public static void bubbleSort(int[] numeros) {
        if (numeros == null || numeros.length < 2) {
            return;
        }

        int n = numeros.length;
        int numTroca = 0;

        for (int i = 0; i < n - 1; i++) {
            boolean trocou = false;
            for (int j = 0; j < n - 1 - i; j++) {
                if (numeros[j] > numeros[j + 1]) {
                    int temp = numeros[j];
                    numeros[j] = numeros[j + 1];
                    numeros[j + 1] = temp;
                    trocou = true;
                    numTroca++;

                    System.out.printf(
                        "Troca %d (índices %d <-> %d, valores %d <-> %d): %s%n",
                        numTroca,
                        j,
                        j + 1,
                        numeros[j + 1],
                        numeros[j],
                        Arrays.toString(numeros)
                    );
                }
            }
            if (!trocou) {
                break;
            }
        }
    }

    private static void exibirVetor(String rotulo, int[] numeros) {
        System.out.print(rotulo + ": ");
        for (int i = 0; i < numeros.length; i++) {
            System.out.print(numeros[i]);
            if (i < numeros.length - 1) {
                System.out.print(" ");
            }
        }
        System.out.println();
    }

    public static void main(String[] args) {
        int[] numeros = {42, 7, 19, 3, 25};

        exibirVetor("Antes", numeros);
        bubbleSort(numeros);
        exibirVetor("Depois", numeros);
    }
}