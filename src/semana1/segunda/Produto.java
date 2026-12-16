package semana1.segunda;

/**
 * Segunda — encapsulamento de verdade.
 *
 * Regras: - campos privados: nome, precoCentavos, estoqueMinimo; - o construtor
 * rejeita nome vazio/nulo e preço negativo com IllegalArgumentException (a
 * entidade valida, não confia em quem chama); - abaixoDoMinimo(estoqueAtual)
 * diz se o estoque caiu abaixo do mínimo.
 */
public class Produto {

    // TODO: declare os três campos privados.
    private String nome;
    private long precoCentavos;
    private int estoqueMinimo;

    public Produto(String nome, long precoCentavos, int estoqueMinimo) {
        // TODO: valide e atribua.

        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("Nome não pode ser nulo ou vazio");
        }
        if (precoCentavos < 0) {
            throw new IllegalArgumentException("Preço não pode ser negativo");
        }

        if (estoqueMinimo < 0) {
            throw new IllegalArgumentException("Estoque mínimo não pode ser negativo");
        }

        this.nome = nome;
        this.precoCentavos = precoCentavos;
        this.estoqueMinimo = estoqueMinimo;
    }

    public String nome() {
        return nome;
    }

    public long precoCentavos() {
        return precoCentavos;
    }

    public boolean abaixoDoMinimo(int estoqueAtual) {
        return estoqueAtual < this.estoqueMinimo;
    }
}
