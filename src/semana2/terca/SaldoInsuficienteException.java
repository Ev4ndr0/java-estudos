package semana2.terca;

public class SaldoInsuficienteException extends IllegalStateException {

    private final String sku;
    private final long saldoAtual;
    private final long quantidadePedida;

    public SaldoInsuficienteException(String sku, long saldoAtual, long quantidadePedida) {
        super("Saldo insuficiente para o SKU " + sku + ": saldo atual = " + saldoAtual + ", quantidade pedida = " + quantidadePedida);

        if (sku == null || sku.isBlank()) {
            throw new IllegalArgumentException("sku não pode ser nulo ou vazio");
        }
        if (saldoAtual < 0) {
            throw new IllegalArgumentException("saldoAtual não pode ser negativo");
        }
        if (quantidadePedida <= 0) {
            throw new IllegalArgumentException("quantidadePedida não pode ser negativa");
        }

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
