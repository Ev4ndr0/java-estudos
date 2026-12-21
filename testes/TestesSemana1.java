package testes;

/**
 * Testes da Semana 1, sem framework: rode e veja o que já passa. Cada linha
 * [OK] é um exercício vencido; [FALTA] mostra o próximo passo.
 */
public class TestesSemana1 {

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
        // Segunda — Produto com validação
        verifica("segunda: Produto guarda nome e preço", () -> {
            var p = new semana1.segunda.Produto("Arroz 5kg", 2490, 5);
            verdade(p.nome().equals("Arroz 5kg"), "nome");
            igual(2490, p.precoCentavos(), "preço");
        });
        verifica("segunda: Produto rejeita preço negativo", () -> {
            try {
                new semana1.segunda.Produto("Arroz", -1, 5);
                throw new AssertionError("devia lançar IllegalArgumentException");
            } catch (IllegalArgumentException esperado) {
                // passou
            }
        });
        verifica("segunda: abaixoDoMinimo", () -> {
            var p = new semana1.segunda.Produto("Arroz", 2490, 5);
            verdade(p.abaixoDoMinimo(3), "3 < 5 devia ser true");
            verdade(!p.abaixoDoMinimo(5), "5 < 5 devia ser false");
        });

        // Terça — Plano, record e Venda
        verifica("terça: Plano com os valores da loja", () -> {
            igual(4900, semana1.terca.Plano.ESSENCIAL.precoMensalCentavos(), "essencial");
            igual(3, semana1.terca.Plano.PRO.limitePdvs(), "pro pdvs");
            igual(19700L * 12, semana1.terca.Plano.PREMIUM.precoAnualCentavos(), "premium anual");
        });
        verifica("terça: Venda soma os itens", () -> {
            var arroz = new semana1.terca.Produto("ARZ5", "Arroz 5kg", 2490);
            var feijao = new semana1.terca.Produto("FEJ1", "Feijão 1kg", 890);
            var venda = new semana1.terca.Venda();
            venda.adicionar(new semana1.terca.ItemVenda(arroz, 2));
            venda.adicionar(new semana1.terca.ItemVenda(feijao, 3));
            igual(2490L * 2 + 890L * 3, venda.totalCentavos(), "total");
            venda.fechar();
        });
        verifica("terça: venda vazia não fecha", () -> {
            try {
                new semana1.terca.Venda().fechar();
                throw new AssertionError("devia lançar IllegalStateException");
            } catch (IllegalStateException esperado) {
                // passou
            }
        });

        // Quarta — collections
        verifica("quarta: nomes únicos normalizados", () -> {
            var catalogo = new semana1.quarta.Catalogo();
            var unicos = catalogo.nomesUnicos(java.util.List.of("Arroz", "arroz", " Feijão "));
            verdade(unicos.size() == 2 && unicos.contains("arroz"), "esperava {arroz, feijão}");
        });
        verifica("quarta: filtra por preço mínimo", () -> {
            var catalogo = new semana1.quarta.Catalogo();
            var filtrados = catalogo.acimaDoPreco(java.util.List.of(500L, 1500L, 900L), 900);
            verdade(filtrados.equals(java.util.List.of(1500L, 900L)), "esperava [1500, 900]");
        });

        // Sexta — estoque com Map
        verifica("sexta: estoque entra, baixa e esgota", () -> {
            var estoque = new semana1.sexta.EstoqueMemoria();
            estoque.registrar("ARZ5", 10);
            estoque.baixar("ARZ5", 4);
            igual(6, estoque.saldo("ARZ5"), "saldo");
            estoque.baixar("ARZ5", 6);
            verdade(estoque.esgotados().contains("ARZ5"), "ARZ5 devia estar esgotado");
        });
        verifica("sexta: baixar sem saldo não muda nada", () -> {
            var estoque = new semana1.sexta.EstoqueMemoria();
            estoque.registrar("FEJ1", 2);
            try {
                estoque.baixar("FEJ1", 5);
                throw new AssertionError("devia lançar IllegalStateException");
            } catch (IllegalStateException esperado) {
                igual(2, estoque.saldo("FEJ1"), "saldo intacto");
            }
        });

        System.out.println();
        System.out.println(ok + " ok, " + falta + " por fazer. Bom estudo!");
    }
}
