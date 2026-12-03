class BancoDeDadosMySQL implements RepositorioDePedidos {

    @Override
    public void salvar(Pedido pedido) {
        System.out.println("Salvando pedido no MySQL...");
    }
}
