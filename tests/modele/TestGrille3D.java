package modele;

import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.*;

public class TestGrille3D {

    private Grille3D espace;

    @Before
    public void setUp() {
        espace = new Grille3D(4, 3, 2);
    }

    @Test
    public void testTailleCompteTousLesNiveaux() {
        assertEquals(5 * 4 * 3, espace.getTaille());
        assertEquals(2, espace.getHauteur());
    }

    @Test
    public void testGetCaseRenvoieLesBonnesCoordonnees() {
        Case3D c = espace.getCase(3, 2, 1);
        assertEquals(3, c.getX());
        assertEquals(2, c.getY());
        assertEquals(1, c.getZ());
        assertEquals(new Case3D(4, 3, 2), espace.getCase(4, 3, 2));
    }

    @Test
    public void testGetCaseSansZRenvoieLeSol() {
        assertEquals(new Case3D(1, 1, 0), espace.getCase(1, 1));
    }

    @Test
    public void testContientRespecteLesBornes() {
        assertTrue(espace.contient(0, 0, 0));
        assertTrue(espace.contient(4, 3, 2));
        assertFalse(espace.contient(5, 0, 0));
        assertFalse(espace.contient(0, 4, 0));
        assertFalse(espace.contient(0, 0, 3));
        assertFalse(espace.contient(-1, 0, 0));
        assertFalse(espace.contient(0, -1, 0));
        assertFalse(espace.contient(0, 0, -1));
    }

    @Test(expected = IndexOutOfBoundsException.class)
    public void testCaseAuDessusDuPlafondRefusee() {
        espace.getCase(0, 0, 3);
    }

    @Test(expected = IndexOutOfBoundsException.class)
    public void testCaseNegativeRefusee() {
        espace.getCase(-1, 0, 1);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testHauteurNulleInterdite() {
        new Grille3D(4, 4, 0);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testDimensionNegativeInterdite() {
        new Grille3D(-1, 4, 2);
    }

    @Test
    public void testGrille3DUtilisableCommeGrille() {
        Grille grille = espace;
        assertEquals(0, ((Case3D) grille.getCase(2, 2)).getZ());
    }
}
