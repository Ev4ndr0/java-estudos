package br.estoque.estoque_api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

public class EstoqueServiceTest {

    @Test
    void baixarOK() {
        EstoqueService estoqueService = new EstoqueService();
        estoqueService.registrar("SKU1", 6);
        estoqueService.baixar("SKU1", 4);
        assertEquals(2, estoqueService.saldo("SKU1"));
    }

    @Test
    void baixarSaldoInsuficiente() {
        EstoqueService estoqueService = new EstoqueService();
        estoqueService.registrar("SKU1", 2);
        try {
            estoqueService.baixar("SKU1", 5);
        } catch (IllegalStateException e) {
            assertEquals("Saldo insuficiente para SKU SKU1: saldo atual 2, quantidade pedida 5", e.getMessage());
        }
    }

    @Test
    void saldoOk() {
        EstoqueService estoqueService = new EstoqueService();
        estoqueService.registrar("SKU1", 10);
        assertEquals(10, estoqueService.saldo("SKU1"));
    }
}
