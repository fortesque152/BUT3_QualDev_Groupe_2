package strategie;

import enumerations.EDirection;

/**
 * Règles d'orientation communes à toutes les stratégies : rotation de 90 degrés
 * et vecteur de déplacement associé à chaque direction (le nord fait décroître Y).
 */
public final class Orientation {

    /** Ordre horaire : N, E, S, W. */
    private static final EDirection[] SENS_HORAIRE = {
            EDirection.NORTH, EDirection.EAST, EDirection.SOUTH, EDirection.WEST};

    private Orientation() {
    }

    /**
     * @param quarts nombre de quarts de tour, positif = horaire (droite), négatif = gauche.
     */
    public static EDirection pivoter(EDirection sens, int quarts) {
        int index = indexDe(sens);
        int n = SENS_HORAIRE.length;
        return SENS_HORAIRE[((index + quarts) % n + n) % n];
    }

    /** Nombre minimal de quarts de tour (entre -1 et 2) pour passer de depart à arrivee. */
    public static int quartsVers(EDirection depart, EDirection arrivee) {
        int ecart = ((indexDe(arrivee) - indexDe(depart)) % 4 + 4) % 4;
        return ecart == 3 ? -1 : ecart;
    }

    public static int dx(EDirection sens) {
        switch (verifier(sens)) {
            case EAST: return 1;
            case WEST: return -1;
            default: return 0;
        }
    }

    public static int dy(EDirection sens) {
        switch (verifier(sens)) {
            case NORTH: return -1;
            case SOUTH: return 1;
            default: return 0;
        }
    }

    private static int indexDe(EDirection sens) {
        verifier(sens);
        for (int i = 0; i < SENS_HORAIRE.length; i++) {
            if (SENS_HORAIRE[i] == sens) {
                return i;
            }
        }
        throw new IllegalArgumentException("Orientation inconnue : " + sens);
    }

    private static EDirection verifier(EDirection sens) {
        if (sens == null) {
            throw new IllegalArgumentException("Orientation du robot absente");
        }
        return sens;
    }
}
