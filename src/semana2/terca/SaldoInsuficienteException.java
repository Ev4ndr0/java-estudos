package semana2.terca;

public class SaldoInsuficienteException extends IllegalStateException {

    private final String sku;
    private final long saldoAtual;
    private final long quantidadePedida;

    public SaldoInsuficienteException(String sku, long saldoAtual, long quantidadePedida) {
        super("Saldo insuficiente para o SKU " + sku + ": saldo atual = " + saldoAtual + ", quantidade pedida = " + quantidadePedida);
        this.sku = sku;
        this.saldoAtual = saldoAtual;
        this.quantidadePedida = quantidadePedida;
    }

    public String sku() {
        return sku;
    }

    public long saldoAtual() {
        return saldoAtual;
    }

    public long quantidadePedida() {
        return quantidadePedida;
    }
}
