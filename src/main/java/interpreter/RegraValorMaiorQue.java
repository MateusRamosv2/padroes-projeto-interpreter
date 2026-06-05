package interpreter;

public class RegraValorMaiorQue implements InterpretadorPromocao {
    private double valorAlvo;

    public RegraValorMaiorQue(double valorAlvo) {
        this.valorAlvo = valorAlvo;
    }

    @Override
    public boolean interpretar(Compra compra) {
        return compra.getValorTotal() > this.valorAlvo;
    }
}