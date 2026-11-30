package strategie;

import enumerations.EDeplacement;
import exceptions.DeplacementException;
import interfaces.IRobot;

/** Déplacement historique au sol : avancer d'une case, pivoter de 90 degrés. */
public class DeplacementStandard implements StrategieDeplacement {

    @Override
    public void deplacer(IRobot robot, EDeplacement commande) throws DeplacementException {
        if (robot == null || commande == null) {
            throw new IllegalArgumentException("Le robot et la commande sont obligatoires");
        }
        switch (commande) {
            case A:
                avancer(robot, nombreCasesParAvance());
                break;
            case D:
                robot.setSens(Orientation.pivoter(robot.getSens(), 1));
                break;
            case G:
                robot.setSens(Orientation.pivoter(robot.getSens(), -1));
                break;
            default:
                // Les commandes de vol (M, B, T, P...) n'ont pas de sens pour un robot au sol.
                throw new IllegalArgumentException("Commande non supportée par un robot au sol : " + commande);
        }
    }

    /** Point d'extension permettant à une stratégie de changer la distance. */
    protected int nombreCasesParAvance() {
        return 1;
    }

    private void avancer(IRobot robot, int distance) throws DeplacementException {
        int x = robot.getCaseFinale().getX() + Orientation.dx(robot.getSens()) * distance;
        int y = robot.getCaseFinale().getY() + Orientation.dy(robot.getSens()) * distance;
        try {
            // Si la destination est hors grille, la position reste inchangée.
            robot.setCaseFinale(robot.getGrille().getCase(x, y));
        } catch (IndexOutOfBoundsException e) {
            throw new DeplacementException("Déplacement Impossible !");
        }
    }
}
