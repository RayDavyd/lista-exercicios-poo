import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        UsuarioService service = new UsuarioService();
        Scanner sc = new Scanner(System.in);
        int opcao;

        do {
            System.out.println("\n1 - Inserir | 2 - Listar | 3 - Remover | 0 - Sair");
            System.out.print("Opção: ");
            String linha = sc.nextLine().trim();
            opcao = linha.isEmpty() ? -1 : Integer.parseInt(linha);

            switch (opcao) {
                case 1 -> {
                    System.out.print("Email: ");
                    String email = sc.nextLine();
                    System.out.print("Nome: ");
                    String nome = sc.nextLine();
                    System.out.print("Senha: ");
                    String senha = sc.nextLine();
                    if (service.inserir(new Usuario(email, nome, senha))) {
                        System.out.println("Usuário cadastrado!");
                    } else {
                        System.out.println("Erro: já existe usuário com esse email.");
                    }
                }
                case 2 -> service.listar();
                case 3 -> {
                    System.out.print("Email a remover: ");
                    String email = sc.nextLine();
                    System.out.println(service.remover(email) ? "Removido!" : "Email não encontrado.");
                }
                case 0 -> System.out.println("Saindo...");
                default -> System.out.println("Opção inválida.");
            }
        } while (opcao != 0);
    }
}