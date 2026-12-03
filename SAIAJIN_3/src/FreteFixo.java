class FreteFixo implements CalculadoraDeFrete {

    private final double valor;

    FreteFixo(double valor) {
        this.valor = valor;
    }

    @Override
    public double calcular() {
        return valor;
    }
}
