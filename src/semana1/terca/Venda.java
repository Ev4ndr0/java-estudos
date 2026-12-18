package semana1.terca;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Venda {

    private final List<ItemVenda> itens = new ArrayList<>();
    private boolean fechada = false;

    public void adicionar(ItemVenda item) {
        if (fechada) {
            throw new IllegalStateException("Venda fechada");
        }
        itens.add(item);
    }

    public long totalCentavos() {
        long total = 0;
        for (ItemVenda item : itens) {
            total += item.subtotalCentavos();
        }
        return total;
    }

    public void fechar() {
        if (fechada) {
            throw new IllegalStateException("Venda já fechada");
        }
        if (itens.isEmpty()) {
            throw new IllegalStateException("Venda vazia");
        }
        fechada = true;
    }

    public List<ItemVenda> itens() {
        return Collections.unmodifiableList(itens);
    }
}
