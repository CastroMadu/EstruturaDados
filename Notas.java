import java.util.Scanner;

public class Notas {

    public static void selectionSort(double[] notas) {
        int n = notas.length;
        for (int i = 0; i < n - 1; i++) {
            int indiceMenor = i;
            for (int j = i + 1; j < n; j++) {
                if (notas[j] < notas[indiceMenor]) {
                    indiceMenor = j;
                }
            }
            if (indiceMenor != i) {
                double temp = notas[i];
                notas[i] = notas[indiceMenor];
                notas[indiceMenor] = temp;
            }
        }
    }

    public static void imprimirNotas(double[] notas) {
        for (int i = 0; i < notas.length; i++) {
            System.out.printf("%.2f", notas[i]);
            if (i < notas.length - 1) {
                System.out.print(" | ");
            }
        }
        System.out.println();
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int quantidade;
        do {
            System.out.print("Digite a quantidade de notas: ");
            while (!scanner.hasNextInt()) {
                System.out.print("Valor inválido. Digite um número inteiro: ");
                scanner.next();
            }
            quantidade = scanner.nextInt();
            if (quantidade <= 0) {
                System.out.println("A quantidade deve ser maior que zero.");
            }
        } while (quantidade <= 0);

        double[] notas = new double[quantidade];

        for (int i = 0; i < quantidade; i++) {
            System.out.print("Digite a nota do aluno " + (i + 1) + ": ");
            while (!scanner.hasNextDouble()) {
                System.out.print("Valor inválido. Digite uma nota numérica (use vírgula ou ponto conforme seu sistema): ");
                scanner.next();
            }
            notas[i] = scanner.nextDouble();
        }

        System.out.println("\nNotas na ordem de entrada:");
        imprimirNotas(notas);

        selectionSort(notas);

        System.out.println("\nNotas em ordem crescente:");
        imprimirNotas(notas);

        scanner.close();
    }
}