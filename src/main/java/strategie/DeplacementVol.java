package strategie;

import enumerations.EDeplacement;
import exceptions.DeplacementException;
import interfaces.IRobot;
import interfaces.IRobotVolant;
import modele.Case3D;

/**
 * Stratégie de déplacement d'un robot volant dans un périmètre 3D.
 * Toute commande impossible lève une DeplacementException et laisse le robot inchangé.
 */
public class DeplacementVol implements StrategieDeplacement {

    @Override
    public void deplacer(IRobot robot, EDeplacement commande) throws DeplacementException {
        if (robot == null || commande == null) {
            throw new IllegalArgumentException("Le robot et la commande sont obligatoires");
        }
        if (!(robot instanceof IRobotVolant)) {
            throw new IllegalArgumentException("La stratégie de vol ne pilote que des robots volants");
        }
        IRobotVolant drone = (IRobotVolant) robot;
        switch (commande) {
            case T: decoller(drone); break;
            case P: atterrir(drone); break;
            case S: exigerEnVol(drone); break;
            case R: retourAuDepart(drone); break;
            case G: drone.setSens(Orientation.pivoter(drone.getSens(), -1)); break;
            case D: drone.setSens(Orientation.pivoter(drone.getSens(), 1)); break;
            case A: avancer(drone, 0); break;
            case AM: avancer(drone, 1); break;
            case AB: avancer(drone, -1); break;
            case M: changerAltitude(drone, 1); break;
            case B: changerAltitude(drone, -1); break;
            default: throw new IllegalArgumentException("Commande inconnue : " + commande);
        }
    }

    private void decoller(IRobotVolant drone) throws DeplacementException {
        if (drone.isEnVol()) {
            throw new DeplacementException("Le drone est déjà en vol");
        }
        Case3D c = drone.getCaseFinale();
        aller(drone, c.getX(), c.getY(), IRobotVolant.ALTITUDE_MIN_VOL);
        drone.setEnVol(true);
    }

    private void atterrir(IRobotVolant drone) throws DeplacementException {
        exigerEnVol(drone);
        Case3D c = drone.getCaseFinale();
        aller(drone, c.getX(), c.getY(), IRobotVolant.ALTITUDE_SOL);
        drone.setEnVol(false);
    }

    private void retourAuDepart(IRobotVolant drone) throws DeplacementException {
        exigerEnVol(drone);
        Case3D depart = drone.getCaseDepart();
        aller(drone, depart.getX(), depart.getY(), drone.getCaseFinale().getZ());
        atterrir(drone);
    }

    /** Avance d'une case dans le sens courant, en variant l'altitude de deltaZ (diagonale si non nul). */
    private void avancer(IRobotVolant drone, int deltaZ) throws DeplacementException {
        exigerEnVol(drone);
        Case3D c = drone.getCaseFinale();
        int x = c.getX() + Orientation.dx(drone.getSens());
        int y = c.getY() + Orientation.dy(drone.getSens());
        allerEnVol(drone, x, y, c.getZ() + deltaZ);
    }

    private void changerAltitude(IRobotVolant drone, int deltaZ) throws DeplacementException {
        exigerEnVol(drone);
        Case3D c = drone.getCaseFinale();
        allerEnVol(drone, c.getX(), c.getY(), c.getZ() + deltaZ);
    }

    /** Déplacement en vol : l'altitude ne peut pas passer sous le niveau minimal de vol. */
    private void allerEnVol(IRobotVolant drone, int x, int y, int z) throws DeplacementException {
        if (z < IRobotVolant.ALTITUDE_MIN_VOL) {
            throw new DeplacementException("Altitude minimale de vol atteinte : utiliser l'atterrissage (P)");
        }
        aller(drone, x, y, z);
    }

    private void aller(IRobotVolant drone, int x, int y, int z) throws DeplacementException {
        if (!drone.getGrille().contient(x, y, z)) {
            throw new DeplacementException(
                    "Déplacement impossible : (" + x + ", " + y + ", " + z + ") hors du périmètre autorisé");
        }
        drone.setCaseFinale(drone.getGrille().getCase(x, y, z));
    }

    private void exigerEnVol(IRobotVolant drone) throws DeplacementException {
        if (!drone.isEnVol()) {
            throw new DeplacementException("Le drone doit d'abord décoller (T)");
        }
    }
}
