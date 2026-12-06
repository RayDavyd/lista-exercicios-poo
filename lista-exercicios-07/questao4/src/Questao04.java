import java.util.Scanner;

public class Questao04 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[] numeros = new int[5];

        preencherArray(scanner, numeros);
        acessarIndice(scanner, numeros);

        scanner.close();
    }

    public static void preencherArray(Scanner scanner, int[] numeros) {
        for (int i = 0; i < numeros.length; i++) {
            System.out.print("Digite um número: ");
            numeros[i] = scanner.nextInt();
        }
    }

    public static void acessarIndice(Scanner scanner, int[] numeros) {
        System.out.print("Digite um índice (0 a 4): ");
        int indice = scanner.nextInt();

        try {
            System.out.println("Valor: " + numeros[indice]);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Erro: índice inválido!");
        }
    }
}
