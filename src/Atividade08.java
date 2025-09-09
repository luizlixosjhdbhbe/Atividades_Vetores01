import java.util.Scanner;

public class Atividade08 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int[] A = new int[8];
        int[] B = new int[8];

        // Leitura dos valores de A
        for (int i = 0; i < 8; i++) {
            System.out.print("Digite o " + (i + 1) + "º número: ");
            A[i] = scanner.nextInt();
            B[i] = A[i] * 3; // já calcula B
        }

        System.out.println("Elementos do vetor B:");
        for (int i = 0; i < 8; i++) {
            System.out.println(B[i]);
        }
    }
}
