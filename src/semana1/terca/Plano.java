package semana1.terca;

/**
 * Terça — enum com atributos e métodos, usando os planos reais de uma
 * loja de assinatura: preço mensal em centavos e limite de PDVs.
 *
 * As constantes já estão declaradas para o projeto compilar desde o
 * primeiro dia; os métodos são o exercício.
 */
public enum Plano {

    ESSENCIAL(4900, 1),
    PRO(9700, 3),
    PREMIUM(19700, 6);

    private final long precoMensalCentavos;
    private final int limitePdvs;

    Plano(long precoMensalCentavos, int limitePdvs) {
        this.precoMensalCentavos = precoMensalCentavos;
        this.limitePdvs = limitePdvs;
    }

    public long precoMensalCentavos() {
        throw new UnsupportedOperationException("TODO terça: precoMensalCentavos()");
    }

    public int limitePdvs() {
        throw new UnsupportedOperationException("TODO terça: limitePdvs()");
    }

    public long precoAnualCentavos() {
        throw new UnsupportedOperationException("TODO terça: precoAnualCentavos() = mensal * 12");
    }
}
