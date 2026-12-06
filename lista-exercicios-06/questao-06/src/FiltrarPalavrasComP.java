import java.util.List;

public class FiltrarPalavrasComP {

    public static void executar(List<String> palavras) {
        palavras.stream()
                .filter(s -> s.toUpperCase().startsWith("P"))
                .forEach(System.out::println);
    }
}
