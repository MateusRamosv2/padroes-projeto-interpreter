package interpreter;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class MotorDeRegrasTest {

    @Test
    void deveAprovarDescontoParaClienteVipComValorAlto() {

        MotorDeRegras motor = new MotorDeRegras("VIP E VALOR_MAIOR_QUE 500");

        Compra compraAprovada = new Compra(true, 600.0);
        assertTrue(motor.interpretar(compraAprovada));
    }

}