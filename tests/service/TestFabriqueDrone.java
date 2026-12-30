package service;

import dao.FileReader;
import enumerations.EDirection;
import modele.Case3D;
import modele.Drone;
import org.junit.Test;

import java.util.Arrays;
import java.util.Collections;

import static org.junit.Assert.*;

public class TestFabriqueDrone {

    private final FabriqueDrone fabrique = new FabriqueDrone();

    @Test
    public void testCreerLeDroneDepuisLeFichier() throws Exception {
        Drone drone = fabrique.creer(new FileReader("src/drone.txt").readLines());
        assertEquals(new Case3D(2, 2, 0), drone.getCaseFinale());
        assertEquals(EDirection.NORTH, drone.getSens());
        assertEquals(5, drone.getGrille().getHauteur());
    }

    @Test(expected = IllegalArgumentException.class)
    public void testPositionDeDepartManquante() {
        fabrique.creer(Collections.singletonList("10 10 5"));
    }

    @Test(expected = IllegalArgumentException.class)
    public void testLigneIncomplete() {
        fabrique.creer(Arrays.asList("10 10", "2 2 N"));
    }

    @Test(expected = IllegalArgumentException.class)
    public void testOrientationInconnue() {
        fabrique.creer(Arrays.asList("10 10 5", "2 2 X"));
    }
}
