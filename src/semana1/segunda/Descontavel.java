package semana1.segunda;

/**
 * Segunda, bloco 2 — interface é o contrato.
 *
 * Crie ProdutoComum e ProdutoPromocional implementando esta interface
 * com regras diferentes de preço final (a promocional aplica um desconto
 * percentual). Depois some um List<Descontavel> sem nenhum if de tipo:
 * é o polimorfismo trabalhando por você.
 */
public interface Descontavel {

    long precoFinalCentavos();
}
