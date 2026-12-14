package semana1.sexta;

/**
 * Sexta — estoque em memória com Map (SKU -> quantidade).
 *
 * - registrar(sku, quantidade): entra estoque (quantidade >= 0);
 * - baixar(sku, quantidade): sai estoque; se não houver saldo, lança
 *   IllegalStateException e nada muda;
 * - saldo(sku): quantidade atual (0 para SKU desconhecido);
 * - esgotados(): SKUs com saldo zero, em ordem alfabética.
 */
public class EstoqueMemoria {

    public void registrar(String sku, int quantidade) {
        throw new UnsupportedOperationException("TODO sexta: registrar()");
    }

    public void baixar(String sku, int quantidade) {
        throw new UnsupportedOperationException("TODO sexta: baixar()");
    }

    public int saldo(String sku) {
        throw new UnsupportedOperationException("TODO sexta: saldo()");
    }

    public java.util.List<String> esgotados() {
        throw new UnsupportedOperationException("TODO sexta: esgotados()");
    }
}
