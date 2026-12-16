package semana1.terca;

/**
 * Terça — record: DTO imutável com equals/hashCode/toString de graça.
 *
 * TODO: transforme esta classe em record Produto(String sku, String nome, long
 * precoCentavos) com validação no construtor compacto: sku e nome não vazios,
 * preço não negativo.
 */
public record Produto(String sku, String nome, long precoCentavos) {

    public Produto {
        if (sku == null || sku.isBlank()) {
            throw new IllegalArgumentException("SKU não pode ser vazio");
        }

        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("Nome não pode ser vazio");
        }

        if (precoCentavos < 0) {
            throw new IllegalArgumentException("Preço não pode ser negativo");
        }
    }
}
