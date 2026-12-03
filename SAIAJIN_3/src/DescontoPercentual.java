class DescontoPercentual implements RegraDeDesconto {

    private final double percentual;

    DescontoPercentual(double percentual) {
        this.percentual = percentual;
    }

    @Override
    public double aplicar(double valor) {
        return valor * (1 - percentual);
    }
}
