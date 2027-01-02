package testes;

public class TestesMeus {

    private static int ok = 0;
    private static int falta = 0;

    private static void verifica(String nome, Runnable teste) {
        try {
            teste.run();
            ok++;
            System.out.println("[OK]    " + nome);
        } catch (UnsupportedOperationException e) {
            falta++;
            System.out.println("[FALTA] " + nome + " — " + e.getMessage());
        } catch (AssertionError e) {
            falta++;
            System.out.println("[FALHA] " + nome + " — " + e.getMessage());
        }
    }

    private static void igual(long esperado, long atual, String oQue) {
        if (esperado != atual) {
            throw new AssertionError(oQue + ": esperado " + esperado + ", veio " + atual);
        }
    }

    private static void verdade(boolean condicao, String oQue) {
        if (!condicao) {
            throw new AssertionError(oQue);
        }
    }

    public static void main(String[] args) {
        verifica("meus: lança SaldoInsuficienteException", () -> {
            var estoque = new semana1.sexta.EstoqueMemoria();
            estoque.registrar("ARZ5", 2);
            try {
                estoque.baixar("ARZ5 ", 5);
                throw new AssertionError("baixar devia lançar SaldoInsuficienteException");
            } catch (semana2.terca.SaldoInsuficienteException e) {
                verdade("ARZ5".equals(e.sku()), "sku normalizado, veio " + e.sku());
                igual(2, e.saldoAtual(), "saldoAtual");
                igual(5, e.quantidadePedida(), "quantidadePedida");
                verdade(e.getMessage().contains("ARZ5"), "mensagem cita o SKU: " + e.getMessage());
            }
            igual(2, estoque.saldo("ARZ5"), "estado intacto depois da falha");
        });

        verifica("meus: Teste de preço final de ProdutoPromocional", () -> {
            var produto = new semana1.segunda.ProdutoPromocional(10000, 10);
            igual(9000, produto.precoFinalCentavos(), "preço final de ProdutoPromocional com 10% de desconto");
            igual(9000, produto.precoFinalCentavos(), "preço final de ProdutoPromocional com 10% de desconto");
        });

        verifica("meus: VendasDia.totalAPartirDe lança exceção para lista nula", () -> {
            try {
                semana2.segunda.VendasDia.totalAPartirDe(null, 1000);
                throw new AssertionError("totalAPartirDe devia lançar NullPointerException");
            } catch (NullPointerException e) {
                verdade(e.getMessage() != null && e.getMessage().contains("vendas"),
                        "mensagem cita vendas, veio: " + e.getMessage());
            }
        });

        verifica("meus: somarCentavos", () -> {
            igual(6000000000L,
                    semana2.quarta.Listas.somarCentavos(java.util.List.of(3000000000L, 3000000000L)),
                    "3000000000L + 3000000000L em Long");
        });
    }
}
