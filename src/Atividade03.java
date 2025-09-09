public class Atividade03 {

        public static void main(String[] args) {
            int[] numeros = {6, 10}; // vetor já inicializado

            System.out.println("Antes da troca:");
            System.out.println(numeros[0] + " - " + numeros[1]);

            // troca simples com variável auxiliar
            int aux = numeros[0];
            numeros[0] = numeros[1];
            numeros[1] = aux;

            System.out.println("Depois da troca:");
            System.out.println(numeros[0] + " - " + numeros[1]);
        }
    }
