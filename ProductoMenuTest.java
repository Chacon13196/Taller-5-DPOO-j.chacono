package uniandes.dpoo.hamburguesas.tests;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import uniandes.dpoo.hamburguesas.mundo.ProductoMenu;

public class ProductoMenuTest
{
    @Test
    void testGetNombre( )
    {
        ProductoMenu p = new ProductoMenu("Hamburguesa", 10000);
        assertEquals("Hamburguesa", p.getNombre());
    }

    @Test
    void testGetPrecio( )
    {
        ProductoMenu p = new ProductoMenu("Hamburguesa", 10000);
        assertEquals(10000, p.getPrecio());
    }

    @Test
    void testGenerarTextoFactura( )
    {
        ProductoMenu p = new ProductoMenu("Hamburguesa", 10000);
        String texto = p.generarTextoFactura();

        assertTrue(texto.contains("Hamburguesa"));
    }
}