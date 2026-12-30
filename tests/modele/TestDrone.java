package modele;

import enumerations.EDeplacement;
import org.junit.Test;
import service.RobotManager;
import strategie.DeplacementVol;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import static enumerations.EDeplacement.T;
import static enumerations.EDirection.NORTH;
import static org.junit.Assert.*;

public class TestDrone {

    @Test
    public void testEtatInitialAuSol() {
        Drone drone = new Drone(5, 5, 3, 1, 2, NORTH);
        assertEquals(new Case3D(1, 2, 0), drone.getCaseFinale());
        assertEquals(drone.getCaseDepart(), drone.getCaseFinale());
        assertEquals(0, drone.getAltitude());
        assertFalse(drone.isEnVol());
        assertEquals(NORTH, drone.getSens());
        assertEquals(3, drone.getGrille().getHauteur());
        assertTrue(drone.getStrategieDeplacement() instanceof DeplacementVol);
    }

    @Test
    public void testPiloteParLeManagerExistant() throws Exception {
        Drone drone = new Drone(5, 5, 3, 1, 2, NORTH);
        new RobotManager(drone).deplacement(T);
        assertEquals(1, drone.getAltitude());
        assertTrue(drone.isEnVol());
    }

    @Test
    public void testStrategieInjecteeUtiliseeParLeManager() throws Exception {
        List<EDeplacement> recues = new ArrayList<>();
        Drone drone = new Drone(5, 5, 3, 1, 2, NORTH, (robot, commande) -> recues.add(commande));
        new RobotManager(drone).deplacement(T);
        assertEquals(Collections.singletonList(T), recues);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testStrategieObligatoire() {
        new Drone(5, 5, 3, 0, 0, NORTH, null);
    }

    @Test(expected = IndexOutOfBoundsException.class)
    public void testDepartHorsPerimetreInterdit() {
        new Drone(5, 5, 3, 6, 0, NORTH);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testOrientationObligatoire() {
        new Drone(5, 5, 3, 0, 0, null);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testPosition2DRefusee() {
        new Drone(5, 5, 3, 0, 0, NORTH).setCaseFinale(new Case(1, 1));
    }

    @Test
    public void testToString() {
        Drone drone = new Drone(5, 5, 3, 1, 2, NORTH);
        assertEquals("Drone en (1, 2, 0), orienté NORTH, au sol", drone.toString());
        drone.setEnVol(true);
        assertTrue(drone.toString().endsWith("en vol"));
    }
}
