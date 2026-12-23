package testes;

/**
 * Testes da terça da Semana 2 (Aula 6 — Exceções bem desenhadas).
 *
 * Como usar:
 * 1. Copie este arquivo para a pasta testes/ do repositório.
 * 2. Os testes chamam semana2.terca.SaldoInsuficienteException: enquanto
 *    ela não existir, o erro "cannot find symbol" é o exercício chamando.
 * 3. Meta da noite: 6 [OK] aqui + 7 [OK] TestesSemana2 + 6 [OK]
 *    TestesConsolidacao + 10 [OK] TestesSemana1, todos verdes.
 */
public class TestesExcecoes {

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
        // Item 1 — exceção de domínio com dados, compatível com o passado
        verifica("excecoes: baixar sem saldo lança SaldoInsuficienteException com dados", () -> {
            var estoque = new semana1.sexta.EstoqueMemoria();
            estoque.registrar("ARZ5", 2);
            try {
                estoque.baixar(" arz5 ", 5);
                throw new AssertionError("baixar devia lançar SaldoInsuficienteException");
            } catch (semana2.terca.SaldoInsuficienteException e) {
                verdade("ARZ5".equals(e.sku()), "sku normalizado, veio " + e.sku());
                igual(2, e.saldoAtual(), "saldoAtual");
                igual(5, e.quantidadePedida(), "quantidadePedida");
                verdade(e.getMessage().contains("ARZ5"), "mensagem cita o SKU: " + e.getMessage());
            }
            igual(2, estoque.saldo("ARZ5"), "estado intacto depois da falha");
        });
        verifica("excecoes: SaldoInsuficienteException continua sendo IllegalStateException", () -> {
            var estoque = new semana1.sexta.EstoqueMemoria();
            try {
                estoque.baixar("FEJ1", 1);
                throw new AssertionError("baixar devia lançar exceção");
            } catch (IllegalStateException esperado) {
                // quem já capturava IllegalStateException continua funcionando
            }
        });

        // Item 2 — null na borda: fail fast com mensagem, não NPE mudo
        verifica("excecoes: VendasDia rejeita lista nula com mensagem", () -> {
            try {
                semana2.segunda.VendasDia.totalAPartirDe(null, 1000);
                throw new AssertionError("totalAPartirDe(null) devia lançar NullPointerException");
            } catch (NullPointerException e) {
                verdade(e.getMessage() != null && e.getMessage().contains("vendas"),
                        "mensagem cita vendas, veio: " + e.getMessage());
            }
            try {
                semana2.segunda.VendasDia.maiorValor(null);
                throw new AssertionError("maiorValor(null) devia lançar NullPointerException");
            } catch (NullPointerException e) {
                verdade(e.getMessage() != null && e.getMessage().contains("vendas"),
                        "mensagem cita vendas, veio: " + e.getMessage());
            }
        });

        // Item 3 — sonda da Aula 6: baixar zero não inventa produto
        verifica("excecoes: baixar zero de SKU desconhecido não cria esgotado", () -> {
            var estoque = new semana1.sexta.EstoqueMemoria();
            estoque.baixar("NOVO1", 0);
            igual(0, estoque.saldo("NOVO1"), "saldo continua zero");
            verdade(estoque.esgotados().isEmpty(),
                    "esgotados devia estar vazio, veio " + estoque.esgotados());
        });
        verifica("excecoes: baixar zero de SKU conhecido não muda nada", () -> {
            var estoque = new semana1.sexta.EstoqueMemoria();
            estoque.registrar("ARZ5", 6);
            estoque.baixar("ARZ5", 0);
            igual(6, estoque.saldo("ARZ5"), "saldo intacto");
            igual(6, estoque.totalItens(), "total intacto");
        });

        // Regressão — entrada inválida continua IllegalArgumentException
        verifica("excecoes: quantidade negativa continua IllegalArgumentException", () -> {
            var estoque = new semana1.sexta.EstoqueMemoria();
            estoque.registrar("ARZ5", 6);
            try {
                estoque.registrar("ARZ5", -1);
                throw new AssertionError("registrar negativo devia lançar");
            } catch (IllegalArgumentException esperado) {
                // passou
            }
            igual(6, estoque.saldo("ARZ5"), "estado intacto depois da rejeição");
        });

        System.out.println();
        System.out.println(ok + " ok, " + falta + " por fazer. Bom estudo!");
    }
}
