package semana2.quarta;

public class Resultado<T> {

    private final T valor;
    private final String erro;

    public Resultado(T valor, String erro) {
        if (valor != null && erro != null) {
            throw new IllegalArgumentException("Resultado não pode ter valor e erro ao mesmo tempo");
        }

        if (valor == null && (erro == null || erro.isBlank())) {
            throw new IllegalArgumentException("Resultado deve ter valor ou erro");
        }

        this.valor = valor;
        this.erro = erro;
    }

    public static <T> Resultado<T> ok(T valor) {
        if (valor == null) {
            throw new IllegalArgumentException("ok(null) não é permitido");
        }
        return new Resultado<>(valor, null);
    }

    public static <T> Resultado<T> falha(String erro) {
        if (erro == null || erro.isBlank()) {
            throw new IllegalArgumentException("falha com erro nulo ou em branco não é permitido");
        }
        return new Resultado<>(null, erro);
    }

    public boolean sucesso() {
        return erro == null;
    }

    public T valor() {
        if (!sucesso()) {
            throw new IllegalStateException("Tentativa de acessar valor em resultado de falha: " + erro);
        }
        return valor;
    }

    public String erro() {
        if (sucesso()) {
            throw new IllegalStateException("Tentativa de acessar erro em resultado de sucesso");
        }
        return erro;
    }

    public T valorOuPadrao(T padrao) {
        return sucesso() ? valor : padrao;
    }
}
