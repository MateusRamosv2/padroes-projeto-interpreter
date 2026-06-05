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

    @Test
    void deveRecusarDescontoParaClienteComumMesmoComValorAlto() {
        MotorDeRegras motor = new MotorDeRegras("VIP E VALOR_MAIOR_QUE 500");

        Compra compraRecusada = new Compra(false, 600.0);
        assertFalse(motor.interpretar(compraRecusada));
    }



    @Test
    void deveAprovarDescontoComRegraAlternativa() {

        MotorDeRegras motor = new MotorDeRegras("VIP OU VALOR_MAIOR_QUE 1000");

        Compra clienteComumGastoAlto = new Compra(false, 1500.0);
        assertTrue(motor.interpretar(clienteComumGastoAlto));

        Compra clienteVipGastoBaixo = new Compra(true, 50.0);
        assertTrue(motor.interpretar(clienteVipGastoBaixo));
    }

    @Test
    void deveLancarExcecaoAoDigitarRegraInvalida() {
        Exception excecao = assertThrows(IllegalArgumentException.class, () -> {
            new MotorDeRegras("VIP E CAMINHAO");
        });

        assertEquals("Regra inválida no lado direito do operador", excecao.getMessage());
    }


}