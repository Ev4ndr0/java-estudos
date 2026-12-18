package semana1.segunda;

/**
 * Segunda, bloco 2 — interface é o contrato.
 *
 * Crie ProdutoComum e ProdutoPromocional implementando esta interface com
 * regras diferentes de preço final (a promocional aplica um desconto
 * percentual). Depois some um List<Descontavel> sem nenhum if de tipo: é o
 * polimorfismo trabalhando por você.
 */
public class ProdutoPromocional implements Descontavel {

    private long precoCentavos;
    private int percentualDesconto;

    public ProdutoPromocional(long precoCentavos, int percentualDesconto) {
        if (precoCentavos < 0) {
            throw new IllegalArgumentException("Preço não pode ser negativo");
        }

        if (percentualDesconto < 0 || percentualDesconto > 100) {
            throw new IllegalArgumentException("Percentual de desconto deve estar entre 0 e 100");
        }

        this.precoCentavos = precoCentavos;
        this.percentualDesconto = percentualDesconto;

    }

    @Override
    public long precoFinalCentavos() {
        return this.precoCentavos = precoCentavos * (100 - percentualDesconto) / 100;

    }
}
