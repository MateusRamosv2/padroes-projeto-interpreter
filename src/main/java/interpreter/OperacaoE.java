package interpreter;

public class OperacaoE implements InterpretadorPromocao {
    private InterpretadorPromocao esquerda;
    private InterpretadorPromocao direita;

    public OperacaoE(InterpretadorPromocao esquerda, InterpretadorPromocao direita) {
        this.esquerda = esquerda;
        this.direita = direita;
    }

    @Override
    public boolean interpretar(Compra compra) {
        return esquerda.interpretar(compra) && direita.interpretar(compra);
    }
}