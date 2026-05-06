package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class StrategyTest {

    @Test
    public void testFreteNormal() {
        EstrategiaFrete normal = new FreteNormal();
        Pedido pedido = new Pedido(10.0, normal);

        assertEquals(15.00, pedido.calcularValorFrete());
    }

    @Test
    public void testFreteExpresso() {
        EstrategiaFrete expresso = new FreteExpresso();
        Pedido pedido = new Pedido(10.0, expresso);

        assertEquals(30.00, pedido.calcularValorFrete());
    }

    @Test
    public void testTrocaDeEstrategiaEmTempoDeExecucao() {
        Pedido pedido = new Pedido(20.0, new FreteNormal());
        assertEquals(30.00, pedido.calcularValorFrete());

        pedido.setEstrategiaFrete(new RetiradaNaLoja());

        assertEquals(0.0, pedido.calcularValorFrete());
    }
}