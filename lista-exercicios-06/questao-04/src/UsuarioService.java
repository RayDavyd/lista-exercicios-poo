
import java.util.LinkedHashMap;
import java.util.Map;

public class UsuarioService {
    private final Map<String, Usuario> usuarios = new LinkedHashMap<>();

    public boolean inserir(Usuario u) {
        String chave = u.getEmail().trim().toLowerCase();
        if (usuarios.containsKey(chave)) {
            return false;
        }
        usuarios.put(chave, u);
        return true;
    }

    public void listar() {
        if (usuarios.isEmpty()) {
            System.out.println("Nenhum usuário cadastrado.");
            return;
        }
        usuarios.values().forEach(System.out::println);
    }

    public boolean remover(String email) {
        return usuarios.remove(email.trim().toLowerCase()) != null;
    }
}
