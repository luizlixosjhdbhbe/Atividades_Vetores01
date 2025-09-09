import java.util.Scanner;

public class Atividade04 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] numeros = new int[3];
        int soma;

        System.out.print("Digite o 1º número: ");
        numeros[0] = sc.nextInt();

        System.out.print("Digite o 2º número: ");
        numeros[1] = sc.nextInt();

        System.out.print("Digite o 3º número: ");
        numeros[2] = sc.nextInt();

        soma = numeros[0] + numeros[1] + numeros[2];

        System.out.println("\nValores inseridos:");
        System.out.println(numeros[0]);
        System.out.println(numeros[1]);
        System.out.println(numeros[2]);

        double media = (double) soma / 3;
        System.out.println("Média dos valores: " + media);

        sc.close();
    }
}

