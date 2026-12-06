import java.util.Arrays;
import java.util.Set;
import java.util.stream.Collectors;

public class PalavrasUnicas {

    public static Set<String> executar(String paragrafo) {
        return Arrays.stream(paragrafo.toLowerCase().split("\\W+"))
                .filter(p -> !p.isEmpty())
                .collect(Collectors.toSet());
    }
}
