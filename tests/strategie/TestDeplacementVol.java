package strategie;

import enumerations.EDeplacement;
import enumerations.EDirection;
import exceptions.DeplacementException;
import modele.Case3D;
import modele.Drone;
import modele.Tondeuse;
import org.junit.Before;
import org.junit.Test;
import service.RobotManager;

import static enumerations.EDeplacement.*;
import static enumerations.EDirection.*;
import static org.junit.Assert.*;

public class TestDeplacementVol {

    private Drone drone;
    private RobotManager manager;

    @Before
    public void setUp() {
        // Périmètre X [0, 5], Y [0, 5], Z [0, 3] ; départ au sol en (2, 2).
        drone = new Drone(5, 5, 3, 2, 2, NORTH);
        manager = new RobotManager(drone);
    }

    private void executer(EDeplacement... commandes) throws DeplacementException {
        for (EDeplacement c : commandes) {
            manager.deplacement(c);
        }
    }

    private void assertPosition(int x, int y, int z, EDirection sens) {
        assertEquals(new Case3D(x, y, z), drone.getCaseFinale());
        assertEquals(sens, drone.getSens());
    }

    /** Vérifie qu'une commande est refusée et ne modifie ni la position ni l'état de vol. */
    private void assertRefusee(EDeplacement commande) {
        Case3D avant = drone.getCaseFinale();
        EDirection sensAvant = drone.getSens();
        boolean enVolAvant = drone.isEnVol();
        try {
            manager.deplacement(commande);
            fail("La commande " + commande + " aurait dû être refusée");
        } catch (DeplacementException attendue) {
            assertEquals(avant, drone.getCaseFinale());
            assertEquals(sensAvant, drone.getSens());
            assertEquals(enVolAvant, drone.isEnVol());
        }
    }

    // ---------------------------------------------------------------- décollage / atterrissage

    @Test
    public void testDecollageQuitteLeSol() throws DeplacementException {
        executer(T);
        assertTrue(drone.isEnVol());
        assertPosition(2, 2, 1, NORTH);
    }

    @Test
    public void testDoubleDecollageRefuse() throws DeplacementException {
        executer(T);
        assertRefusee(T);
    }

    @Test
    public void testAtterrissageRevientAuSol() throws DeplacementException {
        executer(T, M, M, P);
        assertFalse(drone.isEnVol());
        assertPosition(2, 2, 0, NORTH);
    }

    @Test
    public void testCommandesDeVolRefuseesAuSol() {
        for (EDeplacement c : new EDeplacement[]{A, AM, AB, M, B, S, P, R}) {
            assertRefusee(c);
        }
    }

    // ---------------------------------------------------------------- déplacements horizontaux

    @Test
    public void testAvancerDansLesQuatreDirections() throws DeplacementException {
        executer(T, A);
        assertPosition(2, 1, 1, NORTH);
        executer(D, A);
        assertPosition(3, 1, 1, EAST);
        executer(D, A);
        assertPosition(3, 2, 1, SOUTH);
        executer(D, A);
        assertPosition(2, 2, 1, WEST);
    }

    @Test
    public void testSortieCoteNordRefusee() throws DeplacementException {
        executer(T, A, A);
        assertPosition(2, 0, 1, NORTH);
        assertRefusee(A);
    }

    @Test
    public void testSortieCoteEstRefusee() throws DeplacementException {
        executer(T, D, A, A, A);
        assertPosition(5, 2, 1, EAST);
        assertRefusee(A);
    }

    // ---------------------------------------------------------------- altitude

    @Test
    public void testMonterEtDescendre() throws DeplacementException {
        executer(T, M, M);
        assertPosition(2, 2, 3, NORTH);
        executer(B);
        assertPosition(2, 2, 2, NORTH);
    }

    @Test
    public void testPlafondRefuse() throws DeplacementException {
        executer(T, M, M);
        assertRefusee(M);
    }

    @Test
    public void testDescenteSousAltitudeMinimaleRefusee() throws DeplacementException {
        executer(T);
        assertRefusee(B);
    }

    // ---------------------------------------------------------------- diagonales

    @Test
    public void testDiagonaleMontante() throws DeplacementException {
        executer(T, AM);
        assertPosition(2, 1, 2, NORTH);
    }

    @Test
    public void testDiagonaleDescendante() throws DeplacementException {
        executer(T, M, D, AB);
        assertPosition(3, 2, 1, EAST);
    }

    @Test
    public void testDiagonaleAuDessusDuPlafondRefusee() throws DeplacementException {
        executer(T, M, M);
        assertRefusee(AM);
    }

    @Test
    public void testDiagonaleSousAltitudeMinimaleRefusee() throws DeplacementException {
        executer(T);
        assertRefusee(AB);
    }

    @Test
    public void testDiagonaleHorsPerimetreRefusee() throws DeplacementException {
        executer(T, A, A);
        assertRefusee(AM);
    }

    // ---------------------------------------------------------------- rotation, stationnaire, retour

    @Test
    public void testRotationSurPlace() throws DeplacementException {
        executer(T, D);
        assertPosition(2, 2, 1, EAST);
        executer(G, G);
        assertPosition(2, 2, 1, WEST);
        executer(G, G, G, G);
        assertPosition(2, 2, 1, WEST);
    }

    @Test
    public void testRotationPossibleAuSol() throws DeplacementException {
        executer(G);
        assertPosition(2, 2, 0, WEST);
        assertFalse(drone.isEnVol());
    }

    @Test
    public void testVolStationnaireConserveLaPosition() throws DeplacementException {
        executer(T, M, D, A);
        Case3D avant = drone.getCaseFinale();
        executer(S, S, S);
        assertEquals(avant, drone.getCaseFinale());
        assertEquals(EAST, drone.getSens());
        assertTrue(drone.isEnVol());
    }

    @Test
    public void testRetourAuPointDeDepartPuisAtterrissage() throws DeplacementException {
        executer(T, M, A, A, D, AM, A);
        assertPosition(4, 0, 3, EAST);
        executer(R);
        assertPosition(2, 2, 0, EAST);
        assertFalse(drone.isEnVol());
    }

    // ---------------------------------------------------------------- contrat de la stratégie

    @Test(expected = IllegalArgumentException.class)
    public void testStrategieVolRefuseUnRobotAuSol() throws DeplacementException {
        new DeplacementVol().deplacer(new Tondeuse(5, 5, 1, 1, NORTH), A);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testCommandeNullInterdite() throws DeplacementException {
        new DeplacementVol().deplacer(drone, null);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testRobotNullInterdit() throws DeplacementException {
        new DeplacementVol().deplacer(null, T);
    }
}
