package semana1.terca;

import java.util.List;

/**
 * Terça, bloco 2 — modelar o domínio da loja.
 *
 * - ItemVenda: produto + quantidade, com subtotalCentavos();
 * - Venda: lista de itens, totalCentavos(), e a regra "venda sem itens
 *   não fecha" (fechar() lança IllegalStateException se estiver vazia).
 *
 * Critério de pronto: o total bate com o cálculo manual e nenhum campo
 * público mutável sobrou no código.
 */
public class Venda {

    public void adicionar(ItemVenda item) {
        throw new UnsupportedOperationException("TODO terça: adicionar()");
    }

    public long totalCentavos() {
        throw new UnsupportedOperationException("TODO terça: totalCentavos()");
    }

    public void fechar() {
        throw new UnsupportedOperationException("TODO terça: fechar()");
    }

    public List<ItemVenda> itens() {
        throw new UnsupportedOperationException("TODO terça: itens()");
    }
}
