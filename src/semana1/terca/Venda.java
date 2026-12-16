package semana1.terca;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Venda {

    private final List<ItemVenda> itens = new ArrayList<>();

    public void adicionar(ItemVenda item) {
        if (item == null) {
            throw new IllegalArgumentException("Item não pode ser nulo");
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
        if (itens.isEmpty()) {
            throw new IllegalStateException("Venda sem itens não pode ser fechada");
        }
    }

    public List<ItemVenda> itens() {
        return Collections.unmodifiableList(itens);
    }
}
