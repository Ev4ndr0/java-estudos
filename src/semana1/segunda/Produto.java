package semana1.segunda;

/**
 * Segunda — encapsulamento de verdade.
 *
 * Regras:
 * - campos privados: nome, precoCentavos, estoqueMinimo;
 * - o construtor rejeita nome vazio/nulo e preço negativo com
 *   IllegalArgumentException (a entidade valida, não confia em quem chama);
 * - abaixoDoMinimo(estoqueAtual) diz se o estoque caiu abaixo do mínimo.
 */
public class Produto {

    // TODO: declare os três campos privados.

    public Produto(String nome, long precoCentavos, int estoqueMinimo) {
        // TODO: valide e atribua.
        throw new UnsupportedOperationException("TODO segunda: construtor do Produto");
    }

    public String nome() {
        throw new UnsupportedOperationException("TODO segunda: nome()");
    }

    public long precoCentavos() {
        throw new UnsupportedOperationException("TODO segunda: precoCentavos()");
    }

    public boolean abaixoDoMinimo(int estoqueAtual) {
        throw new UnsupportedOperationException("TODO segunda: abaixoDoMinimo()");
    }
}
