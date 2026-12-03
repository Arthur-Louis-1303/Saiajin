import java.util.Map;

class CalculadoraDeDesconto {

    private final Map<TipoCliente, RegraDeDesconto> regras;

    CalculadoraDeDesconto(Map<TipoCliente, RegraDeDesconto> regras) {
        this.regras = regras;
    }

    double aplicar(TipoCliente tipoCliente, double valor) {
        return regras.getOrDefault(tipoCliente, v -> v).aplicar(valor);
    }
}
