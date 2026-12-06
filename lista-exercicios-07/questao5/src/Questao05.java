public class Questao05 {

    public static void main(String[] args) {
        try {
            verificarIdade(200);
        } catch (IdadeInvalidaException e) {
            System.out.println(e.getMessage());
        }
    }

    public static void verificarIdade(int idade)
            throws IdadeInvalidaException {

        if (idade < 0 || idade > 150) {
            throw new IdadeInvalidaException("Idade inválida!");
        }

        System.out.println("Idade válida: " + idade);
    }
}
