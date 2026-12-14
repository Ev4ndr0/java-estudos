package semana1.terca;

/**
 * Terça — record: DTO imutável com equals/hashCode/toString de graça.
 *
 * TODO: transforme esta classe em record Produto(String sku, String nome,
 * long precoCentavos) com validação no construtor compacto: sku e nome
 * não vazios, preço não negativo.
 */
public class Produto {

    public Produto(String sku, String nome, long precoCentavos) {
        throw new UnsupportedOperationException("TODO terça: vire record com validação");
    }

    public String sku() {
        throw new UnsupportedOperationException("TODO terça: sku()");
    }

    public long precoCentavos() {
        throw new UnsupportedOperationException("TODO terça: precoCentavos()");
    }
}
