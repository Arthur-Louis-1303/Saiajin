import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

class Pedido {

    private final TipoCliente tipoCliente;
    private final String emailCliente;
    private final List<Double> itens = new ArrayList<>();
    private final CalculadoraDeFrete calculadoraDeFrete;
    private double valorFinal;

    Pedido(TipoCliente tipoCliente, String emailCliente, CalculadoraDeFrete calculadoraDeFrete) {
        this.tipoCliente = tipoCliente;
        this.emailCliente = emailCliente;
        this.calculadoraDeFrete = calculadoraDeFrete;
    }

    void adicionarItem(double preco) {
        itens.add(preco);
    }

    double calcularTotal() {
        double soma = 0;
        for (double preco : itens) {
            soma += preco;
        }
        return soma + calculadoraDeFrete.calcular();
    }

    void definirValorFinal(double valorFinal) {
        this.valorFinal = valorFinal;
    }

    TipoCliente getTipoCliente() {
        return tipoCliente;
    }

    String getEmailCliente() {
        return emailCliente;
    }

    List<Double> getItens() {
        return Collections.unmodifiableList(itens);
    }

    double getValorFinal() {
        return valorFinal;
    }
}
