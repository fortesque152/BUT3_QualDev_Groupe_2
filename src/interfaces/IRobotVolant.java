package interfaces;

import modele.Case3D;
import modele.Grille3D;

/** Robot capable d'évoluer dans un espace en trois dimensions. */
public interface IRobotVolant extends IRobot {

    /** Altitude au sol. */
    int ALTITUDE_SOL = 0;
    /** Altitude minimale tant que le robot est en vol. */
    int ALTITUDE_MIN_VOL = 1;

    @Override
    Case3D getCaseFinale();

    @Override
    Grille3D getGrille();

    Case3D getCaseDepart();

    boolean isEnVol();

    void setEnVol(boolean enVol);
}
