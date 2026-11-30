package start;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import static org.junit.Assert.assertTrue;

/** Test de fumée : les applications de démonstration s'exécutent sans erreur. */
public class TestDemarrage {

    private final ByteArrayOutputStream sortie = new ByteArrayOutputStream();
    private PrintStream sortieOrigine;

    @Before
    public void capturerSortie() {
        sortieOrigine = System.out;
        System.setOut(new PrintStream(sortie));
    }

    @After
    public void restaurerSortie() {
        System.setOut(sortieOrigine);
    }

    @Test
    public void testDemarreTondeuse() throws Exception {
        DemarreTondeuse.main(new String[0]);
        assertTrue(sortie.toString().contains("X = 2, Y = 0"));
    }

    @Test
    public void testDemarreDrone() throws Exception {
        DemarreDrone.main(new String[0]);
        String texte = sortie.toString();
        assertTrue(texte.contains("(7, 5, 2)"));
        assertTrue(texte.contains("hors du périmètre"));
        assertTrue(texte.contains("(2, 2, 0)"));
    }
}
