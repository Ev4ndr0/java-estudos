package testes;

/**
 * Testes da quarta da Semana 2 (Aula 7 — Generics).
 *
 * Como usar:
 * 1. Copie este arquivo para a pasta testes/ do repositório.
 * 2. Os testes chamam semana2.quarta.Resultado e semana2.quarta.Listas:
 *    enquanto elas não existirem, o erro "cannot find symbol" é o
 *    exercício chamando.
 * 3. Meta da noite: 8 [OK] aqui + 6 [OK] TestesExcecoes + 7 [OK]
 *    TestesSemana2 + 6 [OK] TestesConsolidacao + 10 [OK] TestesSemana1.
 */
public class TestesGenericos {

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

    private static void igual(Object esperado, Object atual, String oQue) {
        if (!java.util.Objects.equals(esperado, atual)) {
            throw new AssertionError(oQue + ": esperado " + esperado + ", veio " + atual);
        }
    }

    private static void verdade(boolean condicao, String oQue) {
        if (!condicao) {
            throw new AssertionError(oQue);
        }
    }

    private static void lancaIllegalArgument(Runnable acao, String oQue) {
        try {
            acao.run();
            throw new AssertionError(oQue + ": devia lançar IllegalArgumentException");
        } catch (IllegalArgumentException esperado) {
            // passou
        }
    }

    public static void main(String[] args) {
        // Item 1 — Resultado<T>: um tipo só, qualquer valor dentro
        verifica("generics: Resultado.ok guarda o valor e diz sucesso", () -> {
            var preco = semana2.quarta.Resultado.ok(2490);
            verdade(preco.sucesso(), "ok devia ser sucesso");
            igual(2490, preco.valor(), "valor");
            igual(2490, preco.valorOuPadrao(0), "valorOuPadrao com sucesso ignora o padrão");

            var sku = semana2.quarta.Resultado.ok("ARZ5");
            igual("ARZ5", sku.valor(), "o mesmo Resultado serve para String");
        });
        verifica("generics: Resultado.falha guarda o erro e usa o padrão", () -> {
            semana2.quarta.Resultado<Integer> preco =
                    semana2.quarta.Resultado.falha("produto sem preço");
            verdade(!preco.sucesso(), "falha não é sucesso");
            igual("produto sem preço", preco.erro(), "erro");
            igual(0, preco.valorOuPadrao(0), "valorOuPadrao devolve o padrão na falha");
        });
        verifica("generics: Resultado rejeita estado incoerente", () -> {
            lancaIllegalArgument(() -> semana2.quarta.Resultado.ok(null),
                    "ok(null)");
            lancaIllegalArgument(() -> semana2.quarta.Resultado.falha("   "),
                    "falha com erro em branco");
            lancaIllegalArgument(() -> new semana2.quarta.Resultado<>(2490, "erro"),
                    "valor e erro ao mesmo tempo");
            lancaIllegalArgument(() -> new semana2.quarta.Resultado<Integer>(null, null),
                    "nem valor nem erro");
        });

        // Item 2 — métodos genéricos em Listas
        verifica("generics: primeiroOuPadrao serve para qualquer tipo", () -> {
            igual("arroz",
                    semana2.quarta.Listas.primeiroOuPadrao(
                            java.util.List.of("arroz", "feijão"), "sem item"),
                    "primeiro da lista de textos");
            igual("sem item",
                    semana2.quarta.Listas.primeiroOuPadrao(
                            java.util.List.<String>of(), "sem item"),
                    "lista vazia devolve o padrão");
            igual(2490,
                    semana2.quarta.Listas.primeiroOuPadrao(
                            java.util.List.of(2490, 890), 0),
                    "o mesmo método serve para números");
        });
        verifica("generics: maior com T extends Comparable", () -> {
            igual(2490,
                    semana2.quarta.Listas.maior(java.util.List.of(890, 2490, 1500)),
                    "maior preço");
            igual("feijão",
                    semana2.quarta.Listas.maior(
                            java.util.List.of("arroz", "feijão", "açúcar")),
                    "maior texto na ordem alfabética");
        });
        verifica("generics: maior rejeita lista vazia e nula com contrato", () -> {
            lancaIllegalArgument(
                    () -> semana2.quarta.Listas.maior(java.util.List.<Integer>of()),
                    "maior de lista vazia");
            try {
                semana2.quarta.Listas.maior(null);
                throw new AssertionError("maior(null) devia lançar NullPointerException");
            } catch (NullPointerException e) {
                verdade(e.getMessage() != null && e.getMessage().contains("lista"),
                        "mensagem cita lista, veio: " + e.getMessage());
            }
        });

        // Item 3 — wildcard: List<? extends Number> aceita Integer e Long
        verifica("generics: somarCentavos aceita Integer e Long", () -> {
            igual(3380L,
                    semana2.quarta.Listas.somarCentavos(java.util.List.of(2490, 890)),
                    "2490 + 890 em Integer");
            igual(2500L,
                    semana2.quarta.Listas.somarCentavos(java.util.List.of(2490L, 10L)),
                    "2490 + 10 em Long");
            igual(0L,
                    semana2.quarta.Listas.somarCentavos(java.util.List.of()),
                    "lista vazia soma zero");
        });

        // Refino da Aula 6 (sonda): a exceção de domínio valida os dados
        verifica("refino: SaldoInsuficienteException rejeita dados incoerentes", () -> {
            lancaIllegalArgument(
                    () -> new semana2.terca.SaldoInsuficienteException(null, 2, 5),
                    "sku nulo");
            lancaIllegalArgument(
                    () -> new semana2.terca.SaldoInsuficienteException("ARZ5", -1, 5),
                    "saldo atual negativo");
            lancaIllegalArgument(
                    () -> new semana2.terca.SaldoInsuficienteException("ARZ5", 2, 0),
                    "quantidade pedida zero");
        });

        System.out.println();
        System.out.println(ok + " ok, " + falta + " por fazer. Bom estudo!");
    }
}
