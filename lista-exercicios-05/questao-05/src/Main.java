import java.util.List;

public class Main {
    public static void main(String[] args) {

        List<Imprimivel> documentos = List.of(
                new RelatorioFinanceiro(),
                new Contrato(),
                new RelatorioFinanceiro()
        );

        for (Imprimivel documento : documentos) {
            documento.imprimir();
        }

        RelatorioFinanceiro relatorio = new RelatorioFinanceiro();
        relatorio.enviar("exemplo@email.com");
    }
}