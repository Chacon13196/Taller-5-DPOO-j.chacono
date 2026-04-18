package uniandes.dpoo.hamburguesas.tests;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import uniandes.dpoo.hamburguesas.mundo.Restaurante;

public class RestauranteTest
{
    @Test
    void testIniciarPedido( )
    {
        Restaurante r = new Restaurante();

        try {
            r.iniciarPedido("Juan", "Calle 123");
        } catch (Exception e) {
            fail();
        }

        assertNotNull(r.getPedidoEnCurso());
    }
}