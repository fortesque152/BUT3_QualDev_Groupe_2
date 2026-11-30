package service;

import enumerations.EDeplacement;
import enumerations.EDirection;
import exceptions.DeplacementException;
import interfaces.IRobotVolant;
import modele.Case3D;
import strategie.Orientation;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Pilotage par coordonnées : transforme une position cible (X, Y, Z) en une suite
 * de commandes, puis les exécute via le RobotManager (donc via la stratégie du robot).
 * Une cible Z = 0 signifie « aller à la verticale de (X, Y) puis atterrir ».
 */
public class PiloteDrone {

    private final IRobotVolant drone;
    private final RobotManager manager;

    public PiloteDrone(IRobotVolant drone) {
        if (drone == null) {
            throw new IllegalArgumentException("Un drone est obligatoire");
        }
        this.drone = drone;
        this.manager = new RobotManager(drone);
    }

    /**
     * Vérifie la cible puis calcule les commandes, sans rien exécuter.
     *
     * @throws DeplacementException si la cible est hors du périmètre autorisé.
     */
    public List<EDeplacement> calculerTrajet(int x, int y, int z) throws DeplacementException {
        if (!drone.getGrille().contient(x, y, z)) {
            throw new DeplacementException(
                    "Cible (" + x + ", " + y + ", " + z + ") hors du périmètre autorisé");
        }
        Case3D position = drone.getCaseFinale();
        if (!drone.isEnVol() && position.getX() == x && position.getY() == y && z == IRobotVolant.ALTITUDE_SOL) {
            return Collections.emptyList();
        }

        List<EDeplacement> trajet = new ArrayList<>();
        int altitude = position.getZ();
        if (!drone.isEnVol()) {
            trajet.add(EDeplacement.T);
            altitude = IRobotVolant.ALTITUDE_MIN_VOL;
        }
        int altitudeCible = Math.max(z, IRobotVolant.ALTITUDE_MIN_VOL);
        EDirection sens = drone.getSens();

        int ecartX = x - position.getX();
        if (ecartX != 0) {
            sens = orienter(trajet, sens, ecartX > 0 ? EDirection.EAST : EDirection.WEST);
            altitude = avancer(trajet, Math.abs(ecartX), altitude, altitudeCible);
        }
        int ecartY = y - position.getY();
        if (ecartY != 0) {
            orienter(trajet, sens, ecartY > 0 ? EDirection.SOUTH : EDirection.NORTH);
            altitude = avancer(trajet, Math.abs(ecartY), altitude, altitudeCible);
        }
        for (; altitude < altitudeCible; altitude++) {
            trajet.add(EDeplacement.M);
        }
        for (; altitude > altitudeCible; altitude--) {
            trajet.add(EDeplacement.B);
        }
        if (z == IRobotVolant.ALTITUDE_SOL) {
            trajet.add(EDeplacement.P);
        }
        return trajet;
    }

    /** Calcule puis exécute le trajet vers (x, y, z). Rien n'est exécuté si la cible est invalide. */
    public void allerA(int x, int y, int z) throws DeplacementException {
        for (EDeplacement commande : calculerTrajet(x, y, z)) {
            manager.deplacement(commande);
        }
    }

    /** Ajoute les rotations minimales pour passer de sens à cible. */
    private static EDirection orienter(List<EDeplacement> trajet, EDirection sens, EDirection cible) {
        int quarts = Orientation.quartsVers(sens, cible);
        EDeplacement rotation = quarts < 0 ? EDeplacement.G : EDeplacement.D;
        for (int i = 0; i < Math.abs(quarts); i++) {
            trajet.add(rotation);
        }
        return cible;
    }

    /** Avance de n cases en corrigeant l'altitude en diagonale tant qu'elle diffère de la cible. */
    private static int avancer(List<EDeplacement> trajet, int n, int altitude, int altitudeCible) {
        for (int i = 0; i < n; i++) {
            if (altitude < altitudeCible) {
                trajet.add(EDeplacement.AM);
                altitude++;
            } else if (altitude > altitudeCible) {
                trajet.add(EDeplacement.AB);
                altitude--;
            } else {
                trajet.add(EDeplacement.A);
            }
        }
        return altitude;
    }
}
