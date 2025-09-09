import java.util.Scanner;

public class Atividade06 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int[] valores = new int[10]; // Vetor para armazenar 10 números

        // Leitura dos valores
        for (int i = 0; i < 10; i++) {
            System.out.print("Digite o " + (i + 1) + "º valor inteiro: ");
            valores[i] = scanner.nextInt();
        }

        System.out.println("\nNúmeros pares digitados:");
        // Impressão apenas dos valores pares
        for (int i = 0; i < 10; i++) {
            if (valores[i] % 2 == 0) {
                System.out.println(valores[i]);
            }
        }
    }
}
