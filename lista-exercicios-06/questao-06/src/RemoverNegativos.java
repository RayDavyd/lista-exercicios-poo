import java.util.List;
import java.util.stream.Collectors;

public class RemoverNegativos {

    public static List<Integer> executar(List<Integer> numeros) {
        return numeros.stream()
                .filter(n -> n >= 0)
                .collect(Collectors.toList());
    }
}
