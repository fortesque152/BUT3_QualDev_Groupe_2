package service;

import enumerations.EDeplacement;
import exceptions.DeplacementException;
import modele.Case3D;
import modele.Drone;
import org.junit.Before;
import org.junit.Test;

import java.util.Arrays;
import java.util.Collections;

import static enumerations.EDeplacement.*;
import static enumerations.EDirection.*;
import static org.junit.Assert.*;

public class TestPiloteDrone {

    private Drone drone;
    private PiloteDrone pilote;

    @Before
    public void setUp() {
        // Périmètre X [0, 10], Y [0, 10], Z [0, 5] ; départ au sol en (2, 2).
        drone = new Drone(10, 10, 5, 2, 2, NORTH);
        pilote = new PiloteDrone(drone);
    }

    @Test
    public void testAllerAUneCibleDepuisLeSol() throws DeplacementException {
        pilote.allerA(6, 7, 3);
        assertEquals(new Case3D(6, 7, 3), drone.getCaseFinale());
        assertTrue(drone.isEnVol());
    }

    @Test
    public void testTrajetDecolleTourneEtUtiliseLaDiagonale() throws DeplacementException {
        assertEquals(Arrays.asList(T, D, AM, AM, A, D, A),
                pilote.calculerTrajet(5, 3, 3));
    }

    @Test
    public void testTrajetRotationGaucheEtDescenteDiagonale() throws DeplacementException {
        pilote.allerA(4, 2, 4);
        drone.setSens(NORTH);
        // Vers l'ouest : un quart de tour à gauche, puis descente en avançant.
        assertEquals(Arrays.asList(G, AB, AB, A), pilote.calculerTrajet(1, 2, 2));
        pilote.allerA(1, 2, 2);
        assertEquals(new Case3D(1, 2, 2), drone.getCaseFinale());
        assertEquals(WEST, drone.getSens());
    }

    @Test
    public void testDeplacementVerticalPur() throws DeplacementException {
        pilote.allerA(2, 2, 4);
        assertEquals(Arrays.asList(B, B), pilote.calculerTrajet(2, 2, 2));
        pilote.allerA(2, 2, 2);
        assertEquals(new Case3D(2, 2, 2), drone.getCaseFinale());
    }

    @Test
    public void testDemiTour() throws DeplacementException {
        pilote.allerA(2, 0, 1);
        assertEquals(new Case3D(2, 0, 1), drone.getCaseFinale());
        assertEquals(Arrays.asList(D, D, A, A, A), pilote.calculerTrajet(2, 3, 1));
    }

    @Test
    public void testCibleAuSolAtterritALArrivee() throws DeplacementException {
        pilote.allerA(5, 2, 0);
        assertEquals(new Case3D(5, 2, 0), drone.getCaseFinale());
        assertFalse(drone.isEnVol());
    }

    @Test
    public void testDejaSurLaCibleAuSol() throws DeplacementException {
        assertEquals(Collections.<EDeplacement>emptyList(), pilote.calculerTrajet(2, 2, 0));
    }

    @Test
    public void testDejaSurLaCibleEnVol() throws DeplacementException {
        pilote.allerA(3, 3, 3);
        assertTrue(pilote.calculerTrajet(3, 3, 3).isEmpty());
    }

    @Test
    public void testCibleHorsPerimetreRefuseeSansBouger() {
        int[][] cibles = {{11, 0, 1}, {0, 11, 1}, {0, 0, 6}, {-1, 0, 1}, {0, -1, 1}, {0, 0, -1}};
        for (int[] c : cibles) {
            try {
                pilote.allerA(c[0], c[1], c[2]);
                fail("Cible refusée attendue : " + Arrays.toString(c));
            } catch (DeplacementException attendue) {
                assertEquals(new Case3D(2, 2, 0), drone.getCaseFinale());
                assertFalse(drone.isEnVol());
            }
        }
    }

    @Test
    public void testCoinsDuPerimetreAccessibles() throws DeplacementException {
        pilote.allerA(10, 10, 5);
        assertEquals(new Case3D(10, 10, 5), drone.getCaseFinale());
        pilote.allerA(0, 0, 1);
        assertEquals(new Case3D(0, 0, 1), drone.getCaseFinale());
    }

    @Test(expected = IllegalArgumentException.class)
    public void testDroneObligatoire() {
        new PiloteDrone(null);
    }
}
