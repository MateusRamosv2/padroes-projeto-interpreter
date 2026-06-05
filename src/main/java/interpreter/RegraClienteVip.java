package interpreter;

public class RegraClienteVip implements InterpretadorPromocao {
    @Override
    public boolean interpretar(Compra compra) {
        return compra.isClienteVip();
    }
}