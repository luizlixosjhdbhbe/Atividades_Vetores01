import java.util.Scanner;

public class Atividade07 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String[] nomes = new String[15];

        // Leitura dos nomes
        for (int i = 0; i < 15; i++) {
            System.out.print("Digite o " + (i + 1) + "º nome: ");
            nomes[i] = scanner.nextLine();
        }

        System.out.println("\nNomes na ordem inversa:");
        // Impressão em ordem contrária
        for (int i = 14; i >= 0; i--) {
            System.out.println(nomes[i]);
        }
    }
}
