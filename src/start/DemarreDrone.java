package start;

import exceptions.DeplacementException;
import modele.Drone;
import service.PiloteDrone;
import service.RobotManager;

import static enumerations.EDeplacement.*;
import static enumerations.EDirection.NORTH;

/** Démonstration du drone : commandes unitaires puis pilotage par coordonnées. */
public class DemarreDrone {
    public static void main(String[] args) throws DeplacementException {
        Drone drone = new Drone(10, 10, 5, 2, 2, NORTH);
        RobotManager manager = new RobotManager(drone);
        System.out.println("Départ        : " + drone);

        manager.deplacement(T);
        manager.deplacement(M);
        manager.deplacement(D);
        manager.deplacement(AM);
        manager.deplacement(S);
        System.out.println("Après commandes : " + drone);

        PiloteDrone pilote = new PiloteDrone(drone);
        System.out.println("Trajet vers (7, 5, 2) : " + pilote.calculerTrajet(7, 5, 2));
        pilote.allerA(7, 5, 2);
        System.out.println("Arrivée       : " + drone);

        try {
            pilote.allerA(20, 0, 1);
        } catch (DeplacementException e) {
            System.out.println("Refusé        : " + e.getMessage());
        }

        manager.deplacement(R);
        System.out.println("Retour        : " + drone);
    }
}
