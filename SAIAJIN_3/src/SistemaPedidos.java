import java.util.EnumMap;
import java.util.Map;

public class SistemaPedidos {

    public static void main(String[] args) {
        Map<TipoCliente, RegraDeDesconto> regras = new EnumMap<>(TipoCliente.class);
        regras.put(TipoCliente.COMUM, new DescontoPercentual(0.05));
        regras.put(TipoCliente.VIP, new DescontoPercentual(0.20));
        regras.put(TipoCliente.FUNCIONARIO, new DescontoPercentual(0.50));

        ProcessadorDePedidos processador = new ProcessadorDePedidos(
                new CalculadoraDeDesconto(regras),
                new BancoDeDadosMySQL(),
                new ServicoEmailSMTP());

        Pedido pedido1 = new Pedido(TipoCliente.VIP, "ana@email.com", new FreteFixo(25.00));
        pedido1.adicionarItem(100.0);
        processador.processar(pedido1);

        Pedido pedido2 = new Pedido(TipoCliente.COMUM, "carlos@email.com", new SemFrete());
        pedido2.adicionarItem(50.0);
        processador.processar(pedido2);
    }
}
