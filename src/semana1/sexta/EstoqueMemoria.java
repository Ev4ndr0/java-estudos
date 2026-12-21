package semana1.sexta;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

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

        if (chave == null || chave.isBlank()) {
            throw new IllegalArgumentException("SKU não pode ser nulo ou vazio");
        }

        this.saldos.put(chave, saldos.getOrDefault(chave, 0) + quantidade);

    }

    public String normalizar(String sku) {
        if (sku == null) {
            throw new IllegalArgumentException("SKU não pode ser nulo");
        }
        return sku.strip().toUpperCase(Locale.ROOT);
    }

    public void baixar(String sku, int quantidade) {
        String chave = normalizar(sku);
        if (quantidade < 0) {
            throw new IllegalArgumentException("Quantidade não pode ser negativa");
        }

        if (chave == null || chave.isBlank()) {
            throw new IllegalArgumentException("SKU não pode ser nulo ou vazio");
        }

        int saldoAtual = saldos.getOrDefault(chave, 0);
        if (saldoAtual < quantidade) {
            throw new IllegalStateException("Saldo insuficiente para baixar a quantidade solicitada");
        }

        saldos.put(chave, saldoAtual - quantidade);
    }

    public int saldo(String sku, int quantidade) {
        String chave = normalizar(sku);
        return saldos.merge(chave, quantidade, Integer::sum);
    }

    public java.util.List<String> esgotados() {
        List<String> esgotados = new ArrayList<>();
        for (Map.Entry<String, Integer> entry : saldos.entrySet()) {
            if (entry.getValue() == 0) {
                esgotados.add(entry.getKey());
            }
        }
        return esgotados.stream().sorted().toList();
    }
}
