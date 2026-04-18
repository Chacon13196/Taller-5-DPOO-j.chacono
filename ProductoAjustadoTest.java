package uniandes.dpoo.hamburguesas.tests;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import uniandes.dpoo.hamburguesas.mundo.*;

public class ProductoAjustadoTest
{
    @Test
    void testCrearProductoAjustado( )
    {
        ProductoMenu base = new ProductoMenu("Hamburguesa", 10000);
        ProductoAjustado p = new ProductoAjustado(base);

        assertEquals("Hamburguesa", p.getNombre());
    }

    @Test
    void testPrecio( )
    {
        ProductoMenu base = new ProductoMenu("Hamburguesa", 10000);
        ProductoAjustado p = new ProductoAjustado(base);

        assertEquals(base.getPrecio(), p.getPrecio());
    }

    @Test
    void testGenerarTextoFactura( )
    {
        ProductoMenu base = new ProductoMenu("Hamburguesa", 10000);
        ProductoAjustado p = new ProductoAjustado(base);

        String texto = p.generarTextoFactura();

        assertTrue(texto.contains("Hamburguesa"));
    }
}