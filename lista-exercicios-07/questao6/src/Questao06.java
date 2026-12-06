public class Questao06 {

    public static void main(String[] args) {
        try {
            executarOperacao();
        } catch (RuntimeException e) {
            System.out.println("Exceção relançada: " + e.getMessage());
            System.out.println("Causa original: "
                    + e.getCause().getMessage());
        }
    }

    public static void executarOperacao() {
        try {
            throw new IllegalArgumentException("Erro original");
        } catch (IllegalArgumentException e) {
            throw new RuntimeException("Nova exceção", e);
        }
    }
}
