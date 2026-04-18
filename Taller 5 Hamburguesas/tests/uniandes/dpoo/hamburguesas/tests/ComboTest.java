package uniandes.dpoo.hamburguesas.tests;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import java.util.ArrayList;

import uniandes.dpoo.hamburguesas.mundo.*;

public class ComboTest
{
    @Test
    void testPrecio( )
    {
        ProductoMenu p1 = new ProductoMenu("Hamburguesa", 10000);
        ProductoMenu p2 = new ProductoMenu("Papas", 5000);

        ArrayList<ProductoMenu> items = new ArrayList<>();
        items.add(p1);
        items.add(p2);

        Combo combo = new Combo("Combo1", 0.1, items);

        int esperado = (int)((10000 + 5000) * 0.9);
        assertEquals(esperado, combo.getPrecio());
    }
}