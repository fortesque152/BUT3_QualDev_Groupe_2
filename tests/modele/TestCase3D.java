package modele;

import org.junit.Test;

import static org.junit.Assert.*;

public class TestCase3D {

    @Test
    public void testEgaliteParCoordonnees() {
        Case3D a = new Case3D(1, 2, 3);
        assertEquals(a, a);
        assertEquals(new Case3D(1, 2, 3), a);
        assertEquals(new Case3D(1, 2, 3).hashCode(), a.hashCode());
        assertNotEquals(new Case3D(1, 2, 4), a);
        assertNotEquals(new Case3D(1, 3, 3), a);
        assertNotEquals(new Case3D(0, 2, 3), a);
        assertNotEquals(new Case(1, 2), a);
    }

    @Test
    public void testToString() {
        assertEquals("(1, 2, 3)", new Case3D(1, 2, 3).toString());
    }
}
