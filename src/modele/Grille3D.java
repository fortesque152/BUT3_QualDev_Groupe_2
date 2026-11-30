package modele;

import java.util.ArrayList;
import java.util.List;

/**
 * Périmètre de vol autorisé : X dans [0, lignes], Y dans [0, colonnes], Z dans [0, hauteur].
 * Le niveau Z = 0 correspond au sol ; getCase(x, y) renvoie donc la case au sol.
 */
public class Grille3D extends Grille {

    private final int maxX;
    private final int maxY;
    private final int hauteur;
    private final List<Case3D> cases3D;

    public Grille3D(int lignes, int colonnes, int hauteur) {
        super(lignes, colonnes);
        if (lignes < 0 || colonnes < 0) {
            throw new IllegalArgumentException("Les dimensions au sol doivent être positives");
        }
        if (hauteur < 1) {
            throw new IllegalArgumentException("La hauteur doit permettre au moins un niveau de vol");
        }
        this.maxX = lignes;
        this.maxY = colonnes;
        this.hauteur = hauteur;
        this.cases3D = new ArrayList<>();
        for (int x = 0; x <= lignes; x++) {
            for (int y = 0; y <= colonnes; y++) {
                for (int z = 0; z <= hauteur; z++) {
                    cases3D.add(new Case3D(x, y, z));
                }
            }
        }
    }

    public int getHauteur() {
        return hauteur;
    }

    /** @return vrai si (x, y, z) appartient au périmètre autorisé. */
    public boolean contient(int x, int y, int z) {
        return x >= 0 && y >= 0 && z >= 0 && x <= maxX && y <= maxY && z <= hauteur;
    }

    /** @throws IndexOutOfBoundsException si la case est hors du périmètre. */
    public Case3D getCase(int x, int y, int z) {
        if (!contient(x, y, z)) {
            throw new IndexOutOfBoundsException(
                    "Case hors du périmètre : (" + x + ", " + y + ", " + z + ")");
        }
        return cases3D.get((x * (maxY + 1) + y) * (hauteur + 1) + z);
    }

    /** Case au sol (Z = 0). */
    @Override
    public Case3D getCase(int x, int y) {
        return getCase(x, y, 0);
    }

    @Override
    public int getTaille() {
        return cases3D.size();
    }
}
