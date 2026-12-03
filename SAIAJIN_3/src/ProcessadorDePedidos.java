class ProcessadorDePedidos {

    private final CalculadoraDeDesconto calculadoraDeDesconto;
    private final RepositorioDePedidos repositorio;
    private final NotificadorDePedidos notificador;

    ProcessadorDePedidos(CalculadoraDeDesconto calculadoraDeDesconto,
                         RepositorioDePedidos repositorio,
                         NotificadorDePedidos notificador) {
        this.calculadoraDeDesconto = calculadoraDeDesconto;
        this.repositorio = repositorio;
        this.notificador = notificador;
    }

    void processar(Pedido pedido) {
        double valorFinal = calculadoraDeDesconto.aplicar(pedido.getTipoCliente(), pedido.calcularTotal());

        pedido.definirValorFinal(valorFinal);

        repositorio.salvar(pedido);

        notificador.enviarConfirmacao(
                pedido.getEmailCliente(),
                "Pedido confirmado no valor de R$ " + valorFinal);
    }
}
