package testes;

/**
 * Testes da segunda da Semana 2 (Aula 5 — Streams), no mesmo estilo dos
 * testes anteriores: rode e veja o que já passa.
 *
 * Como usar:
 * 1. Copie este arquivo para a pasta testes/ do repositório.
 * 2. Os testes chamam totalItens() e a classe semana2.segunda.VendasDia:
 *    enquanto não existirem, o erro "cannot find symbol" é o exercício
 *    chamando. Crie os métodos retornando 0, veja o [FALHA], implemente.
 * 3. Meta da noite: todos [OK] aqui, os 6 [OK] do TestesConsolidacao e
 *    os 10 [OK] do TestesSemana1 continuando verdes.
 */
public class TestesSemana2 {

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
        // Item 1 — totalItens com stream (o item 3 da consolidação)
        verifica("semana2: totalItens soma os saldos", () -> {
            var estoque = new semana1.sexta.EstoqueMemoria();
            igual(0, estoque.totalItens(), "estoque vazio");
            estoque.registrar("ARZ5", 6);
            estoque.registrar("FEJ1", 2);
            igual(8, estoque.totalItens(), "6 + 2");
            estoque.baixar("FEJ1", 2);
            igual(6, estoque.totalItens(), "depois de baixar o FEJ1");
        });

        // Item 2 — refino: SKU em branco é rejeitado em todos os métodos
        verifica("semana2: saldo de SKU em branco é rejeitado", () -> {
            var estoque = new semana1.sexta.EstoqueMemoria();
            try {
                estoque.saldo("   ");
                throw new AssertionError("saldo devia lançar IllegalArgumentException");
            } catch (IllegalArgumentException esperado) {
                // passou
            }
        });
        verifica("semana2: esgotados em ordem alfabética", () -> {
            var estoque = new semana1.sexta.EstoqueMemoria();
            estoque.registrar("FEJ1", 2);
            estoque.registrar("ARZ5", 6);
            estoque.baixar("FEJ1", 2);
            estoque.registrar("ACU3", 0);
            verdade(estoque.esgotados().equals(java.util.List.of("ACU3", "FEJ1")),
                    "esperava [ACU3, FEJ1], veio " + estoque.esgotados());
        });

        // Item 3 — VendasDia: filter + mapToLong + sum, max + orElse
        verifica("semana2: totalAPartirDe soma só os que passam", () -> {
            igual(3990, semana2.segunda.VendasDia.totalAPartirDe(
                    java.util.List.of(2490L, 890L, 1500L), 1000), "2490 + 1500");
        });
        verifica("semana2: totalAPartirDe sem nenhum acima dá zero", () -> {
            igual(0, semana2.segunda.VendasDia.totalAPartirDe(
                    java.util.List.of(500L, 900L), 1000), "nenhum >= 1000");
            igual(0, semana2.segunda.VendasDia.totalAPartirDe(
                    java.util.List.of(), 1000), "lista vazia");
        });
        verifica("semana2: maiorValor acha o maior", () -> {
            igual(2490, semana2.segunda.VendasDia.maiorValor(
                    java.util.List.of(2490L, 890L, 1500L)), "maior de três");
        });
        verifica("semana2: maiorValor de lista vazia dá zero", () -> {
            igual(0, semana2.segunda.VendasDia.maiorValor(java.util.List.of()), "vazia");
        });

        System.out.println();
        System.out.println(ok + " ok, " + falta + " por fazer. Bom estudo!");
    }
}
