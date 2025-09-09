import java.util.Scanner;

public class Atividade09 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String[] modelos = new String[5];
        double[] consumo = new double[5]; // km por litro

        // Leitura dos modelos e consumos
        for (int i = 0; i < 5; i++) {
            System.out.print("Digite o modelo do " + (i + 1) + "º carro: ");
            modelos[i] = scanner.nextLine();

            System.out.print("Digite o consumo (km por litro) do " + modelos[i] + ": ");
            consumo[i] = scanner.nextDouble();
            scanner.nextLine(); // limpar quebra de linha
        }

        // a) Encontrar o carro mais econômico
        int indiceEconomico = 0;
        for (int i = 1; i < 5; i++) {
            if (consumo[i] > consumo[indiceEconomico]) {
                indiceEconomico = i;
            }
        }

        System.out.println("Carro mais econômico: " + modelos[indiceEconomico]);

        // b) Calcular litros para percorrer 1000 km
        System.out.println("Consumo para percorrer 1000 km:");
        for (int i = 0; i < 5; i++) {
            double litros = 1000 / consumo[i];
            System.out.println(modelos[i] + " consome " + litros + " litros");
        }
    }
}
