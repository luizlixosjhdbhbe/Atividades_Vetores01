import java.util.Scanner;

public class Atividade05 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite o 1º nome: ");
        String nome1 = sc.nextLine();

        System.out.print("Digite o 2º nome: ");
        String nome2 = sc.nextLine();

        System.out.print("Digite o 3º nome: ");
        String nome3 = sc.nextLine();

        System.out.println("Nomes inseridos:");
        System.out.println(nome1);
        System.out.println(nome2);
        System.out.println(nome3);

        sc.close();
    }
}


