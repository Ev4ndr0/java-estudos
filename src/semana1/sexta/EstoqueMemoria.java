package semana1.sexta;

import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import semana2.terca.SaldoInsuficienteException;

/**
 * Sexta — estoque em memória com Map (SKU -> quantidade).
 *
 * - registrar(sku, quantidade): entra estoque (quantidade >= 0); - baixar(sku,
 * quantidade): sai estoque; se não houver saldo, lança IllegalStateException e
 * nada muda; - saldo(sku): quantidade atual (0 para SKU desconhecido); -
 * esgotados(): SKUs com saldo zero, em ordem alfabética.
 */
public class EstoqueMemoria {

    private final Map<String, Integer> saldos = new HashMap<>();

    public void registrar(String sku, int quantidade) {
        String chave = normalizar(sku);
        if (quantidade < 0) {
            throw new IllegalArgumentException("Quantidade não pode ser negativa");
        }

        this.saldos.merge(chave, quantidade, Integer::sum);

    }

    private String normalizar(String sku) {
        if (sku == null || sku.isBlank()) {
            throw new IllegalArgumentException("SKU não pode ser nulo ou vazio");
        }
        return sku.strip().toUpperCase(Locale.ROOT);
    }

    public void baixar(String sku, int quantidade) {
        String chave = normalizar(sku);
        if (quantidade < 0) {
            throw new IllegalArgumentException("Quantidade não pode ser negativa");
        }
        if (quantidade == 0) {
            return;
        }

        int saldoAtual = saldos.getOrDefault(chave, 0);
        if (saldoAtual < quantidade) {
            throw new SaldoInsuficienteException(chave, saldoAtual, quantidade);
        }

        saldos.put(chave, saldoAtual - quantidade);
    }

    public int saldo(String sku) {
        String chave = normalizar(sku);
        return saldos.getOrDefault(chave, 0);
    }

    public java.util.List<String> esgotados() {
        return saldos.entrySet().stream()
                .filter(entry -> entry.getValue() == 0)
                .map(Map.Entry::getKey)
                .sorted()
                .toList();
    }

    public int totalItens() {
        return saldos.values().stream().mapToInt(Integer::intValue).sum();
    }
}
