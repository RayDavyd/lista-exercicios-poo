import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Navegador navegador = new Navegador();
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite o título de uma página para abrir, 'voltar' para retornar ou 'sair'.");

        while (true) {
            System.out.print("> ");
            String entrada = sc.nextLine().trim();

            if (entrada.equalsIgnoreCase("sair")) {
                break;
            } else if (entrada.equalsIgnoreCase("voltar")) {
                navegador.voltar();
            } else if (!entrada.isEmpty()) {
                navegador.abrirPagina(entrada);
            }
        }
        System.out.println("Navegador encerrado.");
    }
}