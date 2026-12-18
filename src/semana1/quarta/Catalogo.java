package semana1.quarta;

import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * Quarta — collections: List, Set, Map.
 *
 * - nomesUnicos: recebe nomes de produtos (com repetições e caixa diferente,
 * ex.: "Arroz" e "arroz") e devolve o Set de nomes normalizados (minúsculas,
 * sem espaços nas pontas); - acimaDoPreco: filtra os preços (em centavos)
 * maiores ou iguais ao mínimo, mantendo a ordem.
 */
public class Catalogo {

    public Set<String> nomesUnicos(List<String> nomes) {

        return nomes.stream()
                .map(String::strip)
                .map(n -> n.toLowerCase(Locale.ROOT))
                .collect(Collectors.toCollection(LinkedHashSet::new));
    }

    public List<Long> acimaDoPreco(List<Long> precosCentavos, long minimoCentavos) {
        return precosCentavos.stream()
                .filter(preco -> preco >= minimoCentavos)
                .toList();
    }
}
