package br.estoque.estoque_api;

import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

import org.springframework.stereotype.Service;

@Service
public class EstoqueService {

    private final Map<String, Integer> saldos = new HashMap<>();

    public void registrar(String sku, int quantidade) {
        String chave = normalizar(sku);
        if (quantidade < 0) {
            throw new IllegalArgumentException("Quantidade não pode ser negativa");
        }

        this.saldos.merge(chave, quantidade, Integer::sum);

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
            throw new IllegalStateException("Saldo insuficiente para SKU " + chave + ": saldo atual " + saldoAtual + ", quantidade pedida " + quantidade);
        }
        saldos.put(chave, saldoAtual - quantidade);
    }

    public long saldo(String sku) {
        String chave = normalizar(sku);
        return saldos.getOrDefault(chave, 0);
    }

    private String normalizar(String sku) {
        if (sku == null || sku.isBlank()) {
            throw new IllegalArgumentException("SKU não pode ser nulo ou vazio");
        }
        return sku.strip().toUpperCase(Locale.ROOT);
    }
}
