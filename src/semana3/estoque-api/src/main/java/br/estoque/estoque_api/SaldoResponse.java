package br.estoque.estoque_api;

import java.util.Objects;

public final class SaldoResponse {

  private final String sku;
  private final long saldo;

  public SaldoResponse(String sku, long saldo) {
    if (sku == null || sku.trim().isEmpty()) {
      throw new IllegalArgumentException("SKU não pode ser vazio");
    }

    if (saldo < 0) {
      throw new IllegalArgumentException("Saldo não pode ser negativo");
    }

    this.sku = sku;
    this.saldo = saldo;
  }

  public String sku() {
    return sku;
  }

  public long saldo() {
    return saldo;
  }

  public String getSku() {
    return sku;
  }

  public long getSaldo() {
    return saldo;
  }

  @Override
  public boolean equals(Object obj) {
    if (this == obj) {
      return true;
    }
    if (!(obj instanceof SaldoResponse)) {
      return false;
    }
    SaldoResponse other = (SaldoResponse) obj;
    return saldo == other.saldo && Objects.equals(sku, other.sku);
  }

  @Override
  public int hashCode() {
    int result = Objects.hashCode(sku);
    result = 31 * result + Long.hashCode(saldo);
    return result;
  }

  @Override
  public String toString() {
    return "SaldoResponse[sku=" + sku + ", saldo=" + saldo + "]";
  }
}
