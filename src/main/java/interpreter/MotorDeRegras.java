package interpreter;

import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Stack;

public class MotorDeRegras implements InterpretadorPromocao {

    private InterpretadorPromocao arvoreSintatica;

    public MotorDeRegras(String regraEscrita) {
        Stack<InterpretadorPromocao> pilha = new Stack<>();
        List<String> elementos = Arrays.asList(regraEscrita.split(" "));
        Iterator<String> iterator = elementos.iterator();

        while (iterator.hasNext()) {
            String elemento = iterator.next();

            if (elemento.equals("VIP")) {
                pilha.push(new RegraClienteVip());

            } else if (elemento.equals("VALOR_MAIOR_QUE")) {
                if (!iterator.hasNext()) throw new IllegalArgumentException("Falta o valor na regra");
                double valor = Double.parseDouble(iterator.next());
                pilha.push(new RegraValorMaiorQue(valor));

            } else if (elemento.equals("E")) {
                InterpretadorPromocao esquerda = pilha.pop();
                InterpretadorPromocao direita = parseProximoTokenTerminal(iterator);
                pilha.push(new OperacaoE(esquerda, direita));

            } else if (elemento.equals("OU")) {
                InterpretadorPromocao esquerda = pilha.pop();
                InterpretadorPromocao direita = parseProximoTokenTerminal(iterator);
                pilha.push(new OperacaoOu(esquerda, direita));
            } else {
                throw new IllegalArgumentException("Elemento de regra inválido: " + elemento);
            }
        }
        arvoreSintatica = pilha.pop();
    }


    private InterpretadorPromocao parseProximoTokenTerminal(Iterator<String> iterator) {
        String elemento = iterator.next();
        if (elemento.equals("VIP")) {
            return new RegraClienteVip();
        }
        if (elemento.equals("VALOR_MAIOR_QUE")) {
            return new RegraValorMaiorQue(Double.parseDouble(iterator.next()));
        }
        throw new IllegalArgumentException("Regra inválida no lado direito do operador");
    }

    @Override
    public boolean interpretar(Compra compra) {
        return arvoreSintatica.interpretar(compra);
    }
}