package semana2.segunda;

import java.util.List;

public class VendasDia {

    public static long totalAPartirDe(List<Long> vendas, long limiteCentavos) {
        return vendas.stream()
                .filter(v -> v >= limiteCentavos)
                .mapToLong(Long::longValue)
                .sum();
    }

    public static long maiorValor(List<Long> vendas) {
        return vendas.stream()
                .mapToLong(Long::longValue)
                .max()
                .orElse(0);
    }
}
