package interpreter;

public class OperacaoOu implements InterpretadorPromocao {
    private InterpretadorPromocao esquerda;
    private InterpretadorPromocao direita;

    public OperacaoOu(InterpretadorPromocao esquerda, InterpretadorPromocao direita) {
        this.esquerda = esquerda;
        this.direita = direita;
    }

    @Override
    public boolean interpretar(Compra compra) {
        return esquerda.interpretar(compra) || direita.interpretar(compra);
    }
}