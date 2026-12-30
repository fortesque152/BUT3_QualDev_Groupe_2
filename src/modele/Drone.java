package modele;

import enumerations.EDirection;
import interfaces.IRobotVolant;
import strategie.DeplacementVol;
import strategie.StrategieDeplacement;

/** Robot drone : il part du sol et vole dans un périmètre 3D borné. */
public class Drone implements IRobotVolant {

    private final Grille3D espace;
    private final Case3D caseDepart;
    private final StrategieDeplacement strategieDeplacement;
    private Case3D caseFinale;
    private EDirection sens;
    private boolean enVol;

    /**
     * @param lignes   borne maximale en X
     * @param colonnes borne maximale en Y
     * @param hauteur  altitude maximale autorisée (au moins 1)
     * @param posX     position de départ au sol en X
     * @param posY     position de départ au sol en Y
     * @param sens     orientation initiale
     */
    public Drone(int lignes, int colonnes, int hauteur, int posX, int posY, EDirection sens) {
        this(lignes, colonnes, hauteur, posX, posY, sens, new DeplacementVol());
    }

    /** Variante permettant de choisir la stratégie de déplacement du drone. */
    public Drone(int lignes, int colonnes, int hauteur, int posX, int posY, EDirection sens,
                 StrategieDeplacement strategieDeplacement) {
        if (sens == null) {
            throw new IllegalArgumentException("L'orientation initiale est obligatoire");
        }
        if (strategieDeplacement == null) {
            throw new IllegalArgumentException("La stratégie de déplacement est obligatoire");
        }
        this.espace = new Grille3D(lignes, colonnes, hauteur);
        this.caseDepart = espace.getCase(posX, posY, ALTITUDE_SOL);
        this.caseFinale = caseDepart;
        this.sens = sens;
        this.strategieDeplacement = strategieDeplacement;
    }

    public int getAltitude() {
        return caseFinale.getZ();
    }

    @Override
    public StrategieDeplacement getStrategieDeplacement() {
        return strategieDeplacement;
    }

    @Override
    public Case3D getCaseFinale() {
        return caseFinale;
    }

    /** Un drone n'accepte qu'une position en trois dimensions. */
    @Override
    public void setCaseFinale(Case caseFinale) {
        if (!(caseFinale instanceof Case3D)) {
            throw new IllegalArgumentException("Un drone exige une position en trois dimensions");
        }
        this.caseFinale = (Case3D) caseFinale;
    }

    @Override public Case3D getCaseDepart() { return caseDepart; }
    @Override public EDirection getSens() { return sens; }
    @Override public void setSens(EDirection sens) { this.sens = sens; }
    @Override public Grille3D getGrille() { return espace; }
    @Override public boolean isEnVol() { return enVol; }
    @Override public void setEnVol(boolean enVol) { this.enVol = enVol; }

    @Override
    public String toString() {
        return "Drone en " + caseFinale + ", orienté " + sens + (enVol ? ", en vol" : ", au sol");
    }
}
