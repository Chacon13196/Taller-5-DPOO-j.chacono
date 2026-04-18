package uniandes.dpoo.hamburguesas.tests;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import uniandes.dpoo.hamburguesas.mundo.*;

public class PedidoTest
{
    @Test
    void testAgregarProducto( )
    {
        Pedido pedido = new Pedido("Juan", "Calle 123");

        ProductoMenu p = new ProductoMenu("Hamburguesa", 10000);
        pedido.agregarProducto(p);

        assertTrue(pedido.getPrecioTotalPedido() > 0);
    }

    @Test
    void testGenerarFactura( )
    {
        Pedido pedido = new Pedido("Juan", "Calle 123");

        ProductoMenu p = new ProductoMenu("Hamburguesa", 10000);
        pedido.agregarProducto(p);

        String factura = pedido.generarTextoFactura();

        assertTrue(factura.contains("Juan"));
        assertTrue(factura.contains("Hamburguesa"));
    }

    @Test
    void testGuardarFactura( )
    {
        Pedido pedido = new Pedido("Juan", "Calle 123");

        ProductoMenu p = new ProductoMenu("Hamburguesa", 10000);
        pedido.agregarProducto(p);

        assertTrue(pedido.getPrecioTotalPedido() > 0);
    }
}