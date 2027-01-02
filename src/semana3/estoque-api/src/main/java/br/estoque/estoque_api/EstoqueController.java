package br.estoque.estoque_api;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class EstoqueController {

    private final EstoqueService estoqueService;

    public EstoqueController(EstoqueService estoqueService) {
        this.estoqueService = estoqueService;
    }

    @GetMapping("/estoque/{sku}")
    public SaldoResponse saldo(@PathVariable String sku) {
        return new SaldoResponse(sku, estoqueService.saldo(sku));
    }
}
