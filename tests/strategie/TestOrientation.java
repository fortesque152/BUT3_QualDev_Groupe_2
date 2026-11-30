package strategie;

import org.junit.Test;

import static enumerations.EDirection.*;
import static org.junit.Assert.*;

public class TestOrientation {

    @Test
    public void testPivoterDansLesDeuxSens() {
        assertEquals(EAST, Orientation.pivoter(NORTH, 1));
        assertEquals(WEST, Orientation.pivoter(NORTH, -1));
        assertEquals(SOUTH, Orientation.pivoter(NORTH, 2));
        assertEquals(NORTH, Orientation.pivoter(WEST, 1));
        assertEquals(NORTH, Orientation.pivoter(NORTH, -8));
    }

    @Test
    public void testQuartsVersChoisitLaRotationMinimale() {
        assertEquals(0, Orientation.quartsVers(NORTH, NORTH));
        assertEquals(1, Orientation.quartsVers(NORTH, EAST));
        assertEquals(2, Orientation.quartsVers(NORTH, SOUTH));
        assertEquals(-1, Orientation.quartsVers(NORTH, WEST));
        assertEquals(-1, Orientation.quartsVers(EAST, NORTH));
    }

    @Test
    public void testVecteurs() {
        assertEquals(0, Orientation.dx(NORTH));
        assertEquals(-1, Orientation.dy(NORTH));
        assertEquals(1, Orientation.dx(EAST));
        assertEquals(0, Orientation.dy(EAST));
        assertEquals(0, Orientation.dx(SOUTH));
        assertEquals(1, Orientation.dy(SOUTH));
        assertEquals(-1, Orientation.dx(WEST));
        assertEquals(0, Orientation.dy(WEST));
    }

    @Test(expected = IllegalArgumentException.class)
    public void testOrientationNullInterdite() {
        Orientation.pivoter(null, 1);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testVecteurSansOrientationInterdit() {
        Orientation.dx(null);
    }
}
