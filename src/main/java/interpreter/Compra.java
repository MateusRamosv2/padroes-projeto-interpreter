package interpreter;

public class Compra {
    private boolean clienteVip;
    private double valorTotal;

    public Compra(boolean clienteVip, double valorTotal) {
        this.clienteVip = clienteVip;
        this.valorTotal = valorTotal;
    }

    public boolean isClienteVip() { return clienteVip; }
    public double getValorTotal() { return valorTotal; }
}