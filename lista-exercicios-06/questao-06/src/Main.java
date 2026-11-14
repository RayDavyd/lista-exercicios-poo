import java.util.Arrays;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        List<Integer> numeros = Arrays.asList(5, -2, 8, -10, 0, 3, -1);
        System.out.println("Sem negativos: " + RemoverNegativos.executar(numeros));

        List<String> palavras = Arrays.asList("Pedra", "Casa", "Papel", "Tesoura", "pato", "Java", "Pilha");
        System.out.println("Iniciam com P:");
        FiltrarPalavrasComP.executar(palavras);

        String paragrafo = "Java é uma linguagem. Java é popular e a linguagem Java é poderosa.";
        System.out.println("Palavras únicas: " + PalavrasUnicas.executar(paragrafo));
    }
}
