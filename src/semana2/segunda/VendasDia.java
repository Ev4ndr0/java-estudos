package semana2.segunda;

import java.util.List;
import java.util.Objects;

public class VendasDia {

    public static long totalAPartirDe(List<Long> vendas, long limiteCentavos) {
        Objects.requireNonNull(vendas, "vendas não pode ser nula");
        return vendas.stream()
                .filter(v -> v >= limiteCentavos)
                .mapToLong(Long::longValue)
                .sum();
    }

    public static long maiorValor(List<Long> vendas) {
        Objects.requireNonNull(vendas, "vendas não pode ser nula");
        return vendas.stream()
                .mapToLong(Long::longValue)
                .max()
                .orElse(0);
    }
}
