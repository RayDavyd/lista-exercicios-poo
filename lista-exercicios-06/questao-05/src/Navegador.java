
import java.util.ArrayDeque;
import java.util.Deque;

public class Navegador {
    private final Deque<String> historico = new ArrayDeque<>();

    public void abrirPagina(String titulo) {
        historico.push(titulo); // nova página no topo
        System.out.println("Página atual: " + historico.peek());
    }

    public void voltar() {
        if (historico.size() <= 1) {
            System.out.println("Não há página anterior.");
            return;
        }
        historico.pop(); // remove a página atual
        System.out.println("Voltando para: " + historico.peek());
    }
}