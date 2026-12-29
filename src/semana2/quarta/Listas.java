package semana2.quarta;

import java.util.List;
import java.util.Objects;

public class Listas {

    public static <T> Resultado<T> primeiro(List<T> lista) {
        if (lista == null || lista.isEmpty()) {
            return Resultado.falha("Lista vazia ou nula");
        }
        return Resultado.ok(lista.get(0));
    }

    public static <T> Resultado<T> ultimo(List<T> lista) {
        if (lista == null || lista.isEmpty()) {
            return Resultado.falha("Lista vazia ou nula");
        }
        return Resultado.ok(lista.get(lista.size() - 1));
    }

    public static <T extends Comparable<? super T>> T maior(List<T> lista) {
        Objects.requireNonNull(lista, "lista não pode ser nula");
        if (lista.isEmpty()) {
            throw new IllegalArgumentException("lista vazia ou nula");
        }
        T maior = lista.get(0);
        for (T item : lista) {
            if (item.compareTo(maior) > 0) {
                maior = item;
            }
        }
        return maior;
    }

    public static Long somarCentavos(List<? extends Number> lista) {
        Objects.requireNonNull(lista, "lista não pode ser nula");
        long soma = 0;
        for (Number item : lista) {
            soma += item.longValue();
        }
        return soma;
    }

    public static <T> T primeiroOuPadrao(List<T> lista, T padrao) {
        if (lista == null || lista.isEmpty()) {
            return padrao;
        }
        return lista.get(0);
    }
}
